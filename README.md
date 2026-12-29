# Smart Device Programming Lab portal (6138)

A Quarto website for the Semester 6 lab, published step by step through the semester.

## Work on it

```bash
conda activate quarto
quarto preview --profile instructor   # all pages, drafts marked
quarto render                         # what students will see, in _site/
```

Built with Quarto 1.8.26. The publishing workflow uses the same version.

## Release a page

1. Delete the line `draft: true` at the top of the page. Release the matching module with its experiment.
2. Run `quarto render` and look at the page.
3. Commit and push to `main`. GitHub Actions publishes it.
4. Optional: mark the state with a tag, for example `git tag week-03 && git push --tags`.

The menu, the search, the experiment list and links on other pages follow the draft flag by themselves. To publish an earlier state, run **Publish portal** from the Actions tab and type the tag name. The next push to `main` publishes the latest state again.

**Drafts are hidden on the website, not in the repository.** If the repository is public, anyone can read the draft files on GitHub. Keep exam questions and unreleased answers somewhere else.

## Where it is published

- Site: <https://tech4alltraining.github.io/sdp_lab/>
- The workflow pushes the rendered site to the `gh-pages` branch. Never edit that branch by hand.
- To publish from this computer without the workflow: `quarto publish gh-pages`.
- On a computer that also uses another GitHub account, put the account name in the remote address: `https://tech4alltraining@github.com/tech4alltraining/sdp_lab.git`.
- If the site does not appear, check that **Settings → Pages** uses the branch `gh-pages`, folder `/ (root)`.

## Folders

| Folder | Contents |
|--------|----------|
| `modules/` | Concept primers with small demos |
| `experiments/` | One page for each experiment |
| `templates/` | Record worksheet, record format, and the two files for authors below |
| `reference/` | Attribute cheat sheet, CO map, legacy notes, project briefs |
| `code/` | The Android source of every demo and experiment |
| `assets/` | Styles and the script for the fill-in record card |

## Add an experiment

1. Copy `templates/_experiment-template.qmd` to `experiments/expNN-name.qmd`.
2. Fill in the `lab:` block at the top. `templates/_lab-record-template.qmd` reads it to build the record card and heading.
3. Add the page to the sidebar in `_quarto.yml`, and a row to `reference/co-mapping.qmd`.

## Code on the pages

Pages include their code from `code/`, so a listing cannot differ from the source that was compiled. After changing an app:

```bash
cd code && ./gradlew assembleDebug
```

This needs JDK 17 or later and an Android SDK with API 36. Set `ANDROID_HOME`, or open `code/` in Android Studio. A new experiment app also needs a line in the `packages` list in `code/build.gradle.kts`.

## Freeze

`freeze: auto` is on, but no page runs code during the build, so there is no `_freeze/` folder yet. If you add a page with executable cells, render it here and commit `_freeze/`. The workflow does not install Python or R.
