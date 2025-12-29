# Homework Overview:
This homework covered Reinforcement Learning with the Multi-Armed-Bandit implementation and Unsupervised Learning with Clustering.
## Methods included:
### bandit.py:
- epsilon_greedy(mab,T,epsilon)
- optimistic_initialization(mab,T,Q0)
- upper_confidence_bounds(mab,T,c)

These methods were then run simultaneously to generate performance plots with different values for epsilon, Q0, and c, from which conclusions were derived for the write-up, which is not included here.

The regular HW6 file does not require any coding for clustering, just conclusions. However, the Extra Credit part (which is included here) did include coding:
### clustering.py:
- random_init(points,k)
- k_means_pp_init(points, k)
- k_means(points,k, init='kpp')
- plot_performance(kpp_scores, spec_scores, k_vals)
- main()
### clustering_classes.py:
- Point class -> distance(self, other)
- Cluster class -> get_centroid(self)
- ClusterSet class -> get_centroids(self)

Like other homeworks, the write-ups that include conclusions are not included in this packet.
