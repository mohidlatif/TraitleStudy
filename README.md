# Traitle

Traitle is a Java simulation that measures how **incomplete penetrance** affects the accuracy of classifying a pedigree's inheritance type. It randomly generates pedigrees for six inheritance types (Mitochondrial, X-Linked Dominant, X-Linked Recessive, Y-Linked, Autosomal Dominant, Autosomal Recessive), applies one of 20 penetrance levels (0.05 to 1.00), and checks whether the penetrance-applied pedigree is still compatible with the inheritance type it was generated from.

Preprint (not peer reviewed): Latif, M. (2026). *Traitle: Quantifying the impact of incomplete penetrance on pedigree classification accuracy* [Preprint]. Zenodo. https://doi.org/10.5281/zenodo.24699748 (all-versions DOI; always resolves to the latest version)

Data: Latif, M. (2026). *Traitle simulation results: pedigree classification data for versions X, Y and Z (unfiltered and ascertained models)* [Data set]. Zenodo. https://doi.org/10.5281/zenodo.24880912 (all-versions DOI). Do not open the CSV files in Excel, which cuts them off at about 1 million rows.

Code: Latif, M. (2026). *Traitle: pedigree simulation code (Java) and R analysis* (Version v1.0.0) [Computer software]. Zenodo. https://doi.org/10.5281/zenodo.24882991 (all-versions DOI)

## Repository layout

| Folder | Version | Model |
|---|---|---|
| `TraitleX-Unfiltered` | X (base) | Unfiltered |
| `TraitleX-Ascertained` | X (base) | Ascertained |
| `TraitleY-Unfiltered` | Y (larger families) | Unfiltered |
| `TraitleY-Ascertained` | Y (larger families) | Ascertained |
| `TraitleZ-Unfiltered` | Z (extra generation) | Unfiltered |
| `TraitleZ-Ascertained` | Z (extra generation) | Ascertained |

**Versions**
- **X:** 2–3 children for the parental couple, 1–3 children per F1 and F2 couple (generations P–F3).
- **Y:** 5–7 children for the parental couple, 3–4 children per F1 and F2 couple (generations P–F3).
- **Z:** same family sizes as X, with an additional F4 generation.

**Models**
- **Unfiltered:** every generated pedigree is kept, including pedigrees with no affected individuals.
- **Ascertained:** a pedigree with no affected individuals is discarded and regenerated until it has at least one affected individual. The number of discards is recorded.

Each folder is a complete, standalone copy of the simulation plus the R Markdown file used to analyze its output. The unfiltered R Markdown files are named with a `0` (e.g. `TraitleX0-Data.Rmd`).

## Running the simulation

Requires Java 14 or later.

```bash
cd TraitleX-Ascertained
javac *.java
java Main
```

`Main` runs 100,000 pedigrees for each of the 6 inheritance types × 20 penetrance levels (12 million rows) and writes `results.csv` to the working directory. Expect a large file and a long run time.

### Output columns (`results.csv`)

| Column | Meaning |
|---|---|
| `DiseaseType` | Inheritance type the pedigree was generated with (M, XLD, XLR, YL, AD, AR) |
| `Penetrance` | Penetrance level applied |
| `Correct` | `true` if the generating inheritance type is among the types the pedigree is compatible with |
| `Diseases` | Number of inheritance types the pedigree is compatible with (0–6) |
| `TriesUntilNonBlank` | Number of pedigrees discarded before this one was kept (ascertained model only) |

## Analysis

Each folder's `.Rmd` file reads `results.csv` from the same folder and produces the unweighted and weighted classification accuracy bar graphs, segmented bar graphs, and (for ascertained models) the discarded-pedigree line graphs. It uses the R packages `tidyverse`, `plotrix`, and `stringr`.

## Author

Mohid Latif

## License

MIT — see `LICENSE`.
