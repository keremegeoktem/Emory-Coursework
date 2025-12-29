"""
Clustering
"""
import numpy as np
import matplotlib.pyplot as plt
from sklearn.cluster import SpectralClustering
from sklearn.metrics.pairwise import pairwise_distances
from sklearn.utils import resample
from operator import methodcaller

from clustering_classes import Cluster, ClusterSet, Point
from data.dogs import DogsDataset
from utils import denormalize_image


def random_init(points, k):
    """
    Arguments:
        points: a list of point objects
        k: Number of initial centroids/medoids
    Returns:
        List of k unique points randomly selected from points
    """
    # TODO: Implement this function
    if k <= 0:
        return []
    idx = np.random.choice(len(points), size=k, replace=False)
    return [points[i] for i in idx]

def k_means_pp_init(points, k):
    """
    Arguments:
        points: a list of point objects
        k: Number of initial centroids/medoids
    Returns:
        List of k unique points selected from points
    """
    # TODO: Implement this function
    if k <= 0:
        return []

    # 1) Randomly select one point as the first centroid.
    centroids = [points[np.random.randint(len(points))]]

    # 2-4) Repeat until k centroids
    while len(centroids) < k:
        d2 = []
        for p in points:
            # distance to nearest chosen centroid
            nearest = min(p.distance(c) for c in centroids)
            d2.append(nearest ** 2)

        d2 = np.array(d2, dtype=np.float64)

        # avoid re-selecting already chosen points (distance 0 -> prob 0 anyway, but be safe)
        for c in centroids:
            for i, p in enumerate(points):
                if p is c:
                    d2[i] = 0.0

        total = d2.sum()
        if total == 0:
            # fallback: pick a random point not already chosen
            remaining = [p for p in points if p not in centroids]
            centroids.append(remaining[np.random.randint(len(remaining))])
        else:
            probs = d2 / total
            next_idx = np.random.choice(len(points), p=probs)
            while points[next_idx] in centroids:
                next_idx = np.random.choice(len(points), p=probs)
            centroids.append(points[next_idx])

    return centroids

def k_means(points, k, init='kpp'):
    """
    Clusters points into k clusters using k_means clustering.
    Arguments:
        points: a list of Point objects
        k: the number of clusters
        init: The method of initialization.
              If init='kpp', use k_means_pp_init to initialize clusters.
              Default value 'kpp'.
    Returns:
        Instance of ClusterSet with k clusters
    """
    # TODO: Implement this function
    if init == 'random':
        centroids = random_init(points, k)
    else:
        centroids = k_means_pp_init(points, k)

    prev_clusters = None

    while True:
        # Assign points to closest centroid
        buckets = [[] for _ in range(k)]
        for p in points:
            dists = [p.distance(c) for c in centroids]
            best_i = int(np.argmin(dists))
            buckets[best_i].append(p)

        # Handle empty clusters by re-seeding that cluster with a random point
        for i in range(k):
            if len(buckets[i]) == 0:
                buckets[i].append(points[np.random.randint(len(points))])

        # Build ClusterSet
        clusters = ClusterSet()
        for i in range(k):
            clusters.add(Cluster(buckets[i]))

        # Stop if converged (same assignments)
        if prev_clusters is not None and clusters.equivalent(prev_clusters):
            return clusters

        # Update centroids
        centroids = clusters.get_centroids()
        prev_clusters = clusters

def spectral_clustering(points, k):
    """
    Uses sklearn's spectral clustering implementation to cluster the input
    data into k clusters
    Arguments:
        points: a list of Points objects
        k: the number of clusters
    Returns:
        Instance of ClusterSet with k clusters
    """
    X = np.array([point.get_features() for point in points])
    spectral = SpectralClustering(
        n_clusters=k, n_init=1, affinity='nearest_neighbors', n_neighbors=50)
    y_pred = spectral.fit_predict(X)
    clusters = ClusterSet()
    for i in range(k):
        cluster_members = [p for j, p in enumerate(points) if y_pred[j] == i]
        clusters.add(Cluster(cluster_members))
    return clusters

def plot_performance(kpp_scores, spec_scores, k_vals):
    """
    Uses matplotlib to generate a graph of performance vs. k
    Arguments:
        kpp_scores: A list of len(k_vals) average purity scores from running
            the k-means algorithm with k_means++ initialization
        spec_scores: A list of len(k_vals) average purity scores from running
            the spectral clustering algorithm
        k_vals: A list of integer k values used to calculate the above scores
    """
    # TODO: Implement this function
    plt.figure()
    if isinstance(kpp_scores, dict):
        for name, scores in kpp_scores.items():
            plt.plot(k_vals, scores, marker='o', label=name)
    else:
        plt.plot(k_vals, kpp_scores, marker='o', label='k-means++')

    plt.plot(k_vals, spec_scores, marker='o', label='spectral')

    plt.xlabel('Number of clusters, k')
    plt.ylabel('Purity')
    plt.legend()
    plt.tight_layout()
    plt.savefig('purity_vs_k.png', dpi=200, bbox_inches='tight')

def get_data():
    """
    Retrieves the data to be used for the k-means clustering as a list of
    Point objects
    """
    dogs = DogsDataset(num_classes=5)
    X, y = dogs.get_batch('train', batch_size=400)
    X = X.reshape((len(X), -1))
    return [Point(image, label) for image, label in zip(X, y)]

def visualize_clusters(kmeans, kpp, spectral):
    """
    Uses matplotlib to generate plots of representative images for each
    of the clustering algorithm. In each image, every row is from the same
    cluster, and from leftmost image is the medoid. Intra-cluster distance
    increases as we go from left to right.
    Arguments:
        - kmeans, kpp, and spectral: ClusterSet instances
    """
    def get_medoid_and_neighbors(points, num=4):
        D = pairwise_distances([p.features for p in points])
        distances = D.mean(axis=0)
        return np.array(points)[np.argsort(distances)[:num]].tolist()

    names = ['k-means', 'k-means++', 'spectral']
    cluster_sets = [kmeans, kpp, spectral]
    clusters_s = [sorted(cs.get_clusters(),
                  key=methodcaller('get_label')) for cs in cluster_sets]

    for i, clusters in enumerate(clusters_s):
        num = 4
        k = len(clusters)
        fig, axes = plt.subplots(nrows=k, ncols=num, figsize=(8,8))
        plt.suptitle(names[i])
        for j in range(k):
            pts = get_medoid_and_neighbors(clusters[j].get_points(), num)
            for n in range(num):
                axes[j,n].imshow(denormalize_image(
                np.reshape(pts[n].features,(32,32,3))), interpolation='bicubic')
            axes[j,0].set_ylabel(clusters[j].get_label())

        for ax in axes.flatten():
            ax.set_xticks([])
            ax.set_yticks([])

        plt.savefig('clusters_viz_{}.png'.format(names[i]),
                    dpi=200, bbox_inches='tight')

def main():
    points = get_data()
    # TODO: Implement this function
    # for part (h) (i)
    if len(points) > 500:
        points_sub = resample(points, n_samples=500, replace=False, random_state=0)
    else:
        points_sub = points

    k_vals = list(range(1, 11))

    random_avgs = []
    kpp_avgs = []
    spec_avgs = []

    # Track best k by avg purity
    best_random_k, best_random_avg = None, -1
    best_kpp_k, best_kpp_avg = None, -1
    best_spec_k, best_spec_avg = None, -1

    # (h) Run 10 times per k and average purity
    for k in k_vals:
        r_scores = []
        p_scores = []
        s_scores = []

        for _ in range(10):
            r_cs = k_means(points_sub, k, init='random')
            p_cs = k_means(points_sub, k, init='kpp')
            s_cs = spectral_clustering(points_sub, k)

            r_scores.append(float(r_cs.get_score()))
            p_scores.append(float(p_cs.get_score()))
            s_scores.append(float(s_cs.get_score()))

        r_avg = float(np.mean(r_scores))
        p_avg = float(np.mean(p_scores))
        s_avg = float(np.mean(s_scores))

        random_avgs.append(r_avg)
        kpp_avgs.append(p_avg)
        spec_avgs.append(s_avg)

        if r_avg > best_random_avg:
            best_random_avg = r_avg
            best_random_k = k
        if p_avg > best_kpp_avg:
            best_kpp_avg = p_avg
            best_kpp_k = k
        if s_avg > best_spec_avg:
            best_spec_avg = s_avg
            best_spec_k = k

    # Plot all 3 on one graph
    plot_performance({'k-means (random)': random_avgs, 'k-means++': kpp_avgs},
                     spec_avgs, k_vals)

    # (i) Report avg/min/max for the best k of each method (run 10 times again)
    def summarize(method_name, run_fn, best_k):
        scores = []
        for _ in range(10):
            cs = run_fn(best_k)
            scores.append(float(cs.get_score()))
        print(f"{method_name} best k = {best_k} avg/min/max = "
              f"{float(np.mean(scores))} {float(np.min(scores))} {float(np.max(scores))}")

    summarize("k-means (random)", lambda kk: k_means(points_sub, kk, init='random'), best_random_k)
    summarize("k-means++",       lambda kk: k_means(points_sub, kk, init='kpp'),    best_kpp_k)
    summarize("spectral",        lambda kk: spectral_clustering(points_sub, kk),     best_spec_k)

    """ part (j) """
    # Display representative examples of each cluster for clustering algorithms
    np.random.seed(0)
    kmeans = k_means(points, 10, 'random')
    kpp = k_means(points, 10, 'kpp')
    spectral = spectral_clustering(points, 10)
    visualize_clusters(kmeans, kpp, spectral)

if __name__ == '__main__':
    main()
