# SwerveTest2026 release guide

Use one branch per change and merge through a reviewed pull request (PR) into `main`. At competition, deploy from a release tag that points to the exact commit the team tested on the robot. The release notes explain why the team trusts that version. The deployment log tells the next shift which version is running.

## Make and review one change

1. **Start a branch from current `main`.** Run `git switch main`, `git pull --ff-only`, then `git switch -c drive/adjust-translation-deadband`. This example changes how far the joystick must move before the robot starts translating. Stage your edits, commit them with a message like `Adjust translation joystick deadband`, and push the branch with `git push -u origin HEAD`.
2. **Open a PR to `main`.** Answer three questions in the description. What changed and why? What did you test and observe? What still needs testing on the robot? Push any follow-up commits to the same branch so the review and test notes stay together.
3. **Ask a teammate to review.** Have them read the diff and check the test plan while their own work stays on a separate branch. For the deadband change, ask them to check that the edit affects translation and that the proposed practice test covers drift and response to small inputs.
4. **Wait for one teammate approval and a passing Robot build.** GitHub Actions runs on PRs targeting `main` and again when commits land on `main`. It uses Java 17 and the Gradle wrapper to compile, package, and run any unit tests. If the check fails, open the job log from the PR, find the first failing step and its error, then push a fix or ask a teammate for help. Gradle's `test NO-SOURCE` means there were no tests to run. Plan hardware testing separately. [Build workflow](.github/workflows/robot-build.yml) · [GitHub's Gradle build guide](https://docs.github.com/en/actions/tutorials/build-and-test-code/java-with-gradle)

## Deploy and test at practice

1. **Pick the revision.** For early feedback, use a specific PR commit. For a release, use a specific merged `main` commit that passed Robot build. In a clean checkout on the team laptop, run `git fetch origin` and `git switch --detach SHA_FROM_GITHUB` with the full commit SHA. Check that `git status --short` prints nothing and `git rev-parse HEAD` matches the intended SHA. (The SHA is the commit's ID.)
2. **Deploy from WPILib.** With the robot disabled, use **Deploy Robot Code** in the WPILib VS Code Command Palette. After it starts, compare the running SHA in the `Robot build` startup line in RioLog with the intended SHA. In Elastic, the same information is under the NetworkTables table `Robot Build`. If the status says `Modified build inputs` or `Unknown`, resolve it and redeploy before using that build for a release. [WPILib deploy guide](https://docs.wpilib.org/en/stable/docs/software/vscode-overview/deploying-robot-code.html) · [Elastic guide](https://docs.wpilib.org/en/stable/docs/software/dashboards/elastic.html)
3. **Record what happened.** In the team's shared deployment log, record the time, robot, deployer, full SHA or release tag, and the result. For the deadband change, an example observation is “No drift with the stick centered. Small forward and sideways inputs moved the robot predictably.” Link the PR so the next shift can find the change and its test plan.

## Publish a competition release

After the driver and programming team accept the hardware results, the student release lead tags the exact SHA from the deployment log. First run `git tag -a robot-2026.1 SHA_FROM_LOG -m "Hardware-tested robot release"` with the actual SHA, then `git push origin robot-2026.1`. Use a new tag each time the team approves a new revision. In GitHub **Releases**, publish using the existing tag and include the PR links, hardware observations, and previous known-good tag if there is one. At competition, check out the chosen release tag and verify the running SHA after deploying. [GitHub release guide](https://docs.github.com/en/repositories/releasing-projects-on-github/managing-releases-in-a-repository)

## Restore a known-good release

Before an event, fetch tags on the pit laptop with `git fetch --tags`. Practice with two tested tags as soon as they exist. In the deployment checkout, use `git switch --detach TAG_NAME` with the chosen known-good tag, then deploy, verify the running SHA, repeat the relevant hardware checks, and record the rollback in the log. Rehearse with the laptop disconnected from the internet while still connected to the robot, so you know it has the dependencies it needs.

GradleRIO leaves old static files on the roboRIO in this project. If a release adds or removes files under `src/main/deploy`, include those files in the rollback check. If a pit fix is needed while `main` has moved ahead, branch from the deployed tag, have a teammate review the fix, build and test it, then tag the tested revision and bring the fix back into `main` through a PR. [Static deploy configuration](build.gradle)

## Set up the process on GitHub

Have a repository admin wait for **Robot build** to appear and pass on GitHub. In **Settings → Branches**, protect `main` by requiring a pull request, one approval, and the **Robot build** status check. Give reviewers and the student release lead the GitHub access they need. Choose a shared home for the deployment log and tell the team where to find it. For the first practice run, record a known-good baseline and publish the first hardware-tested tag. [GitHub branch protection guide](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/managing-a-branch-protection-rule)
