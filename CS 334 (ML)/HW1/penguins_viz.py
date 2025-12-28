import pandas as pd
import numpy as np
import matplotlib.pyplot as plt

def load_csv(path):
    return pd.read_csv(path)

def drop_na_in_numeric(df):
    num_cols = df.select_dtypes(include=np.number).columns
    return df.dropna(subset=num_cols)

def nice_label(s):
    return s.replace("_", " ").title().replace("Mm", " (mm)").replace("G", " (g)")

def plot_species_histograms(df_raw, df_numdrop):
    # raw
    counts_raw = df_raw["species"].value_counts().sort_index()
    plt.figure(figsize=(6,4))
    counts_raw.plot(kind="bar", rot=0)
    plt.title("Species Counts (Original Data)")
    plt.xlabel("Species"); plt.ylabel("Count")
    plt.tight_layout(); plt.show()

    # after dropping rows with NaN in numeric features
    counts_drop = df_numdrop["species"].value_counts().sort_index()
    plt.figure(figsize=(6,4))
    counts_drop.plot(kind="bar", rot=0, color="tab:orange")
    plt.title("Species Counts (After Dropping Numeric-NaN Rows)")
    plt.xlabel("Species"); plt.ylabel("Count")
    plt.tight_layout(); plt.show()

    # print proportions to help justify answer
    pct_raw  = (counts_raw / counts_raw.sum()).rename("raw %")
    pct_drop = (counts_drop / counts_drop.sum()).rename("after-drop %")
    comp = pd.concat([pct_raw, pct_drop], axis=1).fillna(0).round(4)
    print("\n(a) Species proportion comparison (use to justify your answer):")
    print(comp)

def plot_boxplots_by_species(df_numdrop):
    wanted = ["bill_length_mm", "bill_depth_mm", "flipper_length_mm", "body_mass_g"]
    # keep only those that exist in your CSV
    features = [c for c in wanted if c in df_numdrop.columns]

    for feat in features:
        plt.figure(figsize=(6,4))
        # pandas boxplot grouped by 'species'
        df_numdrop.boxplot(column=feat, by="species", grid=False)
        plt.suptitle("")  # remove pandas' automatic suptitle
        plt.title(f"{nice_label(feat)} by Species")
        plt.xlabel("Species"); plt.ylabel(nice_label(feat))
        plt.tight_layout(); plt.show()

def plot_scatter_pairs(df_numdrop):
    features = ["bill_length_mm", "bill_depth_mm", "flipper_length_mm", "body_mass_g"]
    features = [c for c in features if c in df_numdrop.columns]
    if len(features) < 2:
        print("Not enough numeric features found to make pairwise scatterplots.")
        return

    species_vals = df_numdrop["species"].dropna().unique()
    markers = ["o", "^", "s", "D", "P", "X"]  # enough variety if more species appear

    # all unique pairs
    for i in range(len(features)):
        for j in range(i+1, len(features)):
            x, y = features[i], features[j]
            plt.figure(figsize=(6,4))
            for k, sp in enumerate(species_vals):
                m = df_numdrop["species"] == sp
                plt.scatter(
                    df_numdrop.loc[m, x],
                    df_numdrop.loc[m, y],
                    label=sp,
                    marker=markers[k % len(markers)],
                    alpha=0.8
                )
            plt.title(f"{nice_label(y)} vs {nice_label(x)} by Species")
            plt.xlabel(nice_label(x)); plt.ylabel(nice_label(y))
            plt.legend(title="Species")
            plt.tight_layout(); plt.show()

# ---------- main ----------
def main():
    # load
    df_raw = load_csv("data/penguins.csv")

    # make numeric-NA-dropped version (used in a/b/c as specified)
    df_numdrop = drop_na_in_numeric(df_raw)

    # (a)
    plot_species_histograms(df_raw, df_numdrop)

    # (b)
    plot_boxplots_by_species(df_numdrop)

    # (c)
    plot_scatter_pairs(df_numdrop)

    # (d) write your rules in your report, based on the visuals above.
    # (optional) If you want a console hint:
    print("\n(d) Tip: Use flipper_length_mm + body_mass_g for Gentoo (larger),")
    print("bill_length_mm + bill_depth_mm to separate Adelie (shorter, deeper) vs Chinstrap (longer, slimmer).")

if __name__ == "__main__":
    main()