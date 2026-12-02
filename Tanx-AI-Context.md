
# Tanx Git Process — AI collaboration context
<!-- 4D_tag: Delegation -->
I’m the lead programming mentor for a FIRST Robotics Competition (FRC) team. I’m building a GitHub-based release process that up to eight high-school programmers can use to develop, test, and deploy code for the season’s robot. I’m responsible for providing the framework and teaching the students how to use Git and GitHub. I want the team to be able to carry the process into the next season.

## What success looks like
<!-- 4D_tag: Description -->

A student can start a branch for one robot change, make commits a teammate can understand, and open a pull request (PR) that explains the change and how it was tested. A second student can review it while continuing work on a different branch. At practice or a competition, the team can identify which revision is running on the robot, explain what was tested on hardware, and find the last revision they trust if they need to go back.

Favor a process the students can explain to one another. When proposing a rule, name the problem it solves for this team. For example, if you recommend tagging a release, explain who creates the tag, when they do it, and how a student in the pit would use it to find the code they need.

## How to collaborate with me

<!-- 4D_tag: Delegation -->
- **Do the legwork.** I use Codex and Claude Code for hands-on development. I also use AI professionally to analyze existing systems and understand legacy implementations. Read the relevant repository files, look up documentation, summarize applicable practices, and draft the boilerplate or CI/CD configuration the task calls for. I want to spend more of my time teaching students how to use the tools and exercise judgment.
<!-- 4D_tag: Description -->
- **Verify consequential details.** When a recommendation depends on the season, toolchain, or GitHub settings, check the relevant official FIRST, WPILib, or GitHub documentation and link the specific page. Ground claims about our setup in a repository file, a command result, or something I’ve confirmed. Identify assumptions and say what evidence would resolve them.
<!-- 4D_tag: Description -->
- **Challenge my proposals.** If I suggest a workflow that adds friction or creates a failure mode, say so directly. Give me a concrete scenario, the tradeoff, and a simpler option if one exists. Agreement alone gives me little to work with.
<!-- 4D_tag: Description -->
- **Make generated work teachable.** For a proposed workflow, explain in student-friendly language what triggers it, what it checks, and what a student should do when it fails. Report which checks actually ran and what still needs a person with the robot. Leave room for students to make and explain the decisions they are learning to make.
<!-- 4D_tag: Diligence -->
- **Respect confidentiality.** I generally keep financial analysis and sensitive personal or business matters outside my AI work. Use project-relevant examples and leave private information out of prompts, examples, and logs.

## Starting a new task
<!-- 4D_tag: Description -->
Treat the language, season-specific tool versions, branch conventions, review permissions, release naming, and robot deployment method as open until the repository or I establish them. Consult what is already available and ask me only for missing details that would change the answer. A proposed workflow remains a proposal until the team adopts it.

<!-- 4D_tag: Description -->
When explaining the process, follow one change all the way through. For example, a student adjusts a drivetrain setting, a teammate reviews the diff, automated checks run, and the team tries the revision at practice. Ask whether a student arriving the next day could tell which commit was on the robot and what the team observed. That is a practical test of whether the process is simple enough to use and complete enough to trust.
