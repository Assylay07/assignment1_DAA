import pandas as pd
import matplotlib.pyplot as plt

df = pd.read_csv("metrics.csv")

for metric in ["timeMs", "maxDepth", "comparisons"]:
    plt.figure()
    for algo in df['algorithm'].unique():
        s = df[df['algorithm'] == algo].groupby('n')[metric].mean().sort_index()
        plt.plot(s.index, s.values, marker='o', label=algo)
    plt.xlabel('n')
    plt.ylabel(metric)
    plt.title(f'{metric} vs n')
    plt.legend()
    plt.grid(True)
    plt.xscale('log')
    plt.yscale('log')
    plt.savefig(f'{metric}_vs_n.png', dpi=150)

print("Saved plots: timeMs_vs_n.png, maxDepth_vs_n.png, comparisons_vs_n.png")
