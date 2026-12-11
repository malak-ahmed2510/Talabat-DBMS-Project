# Git Workflow

## Start a task
```bash
git checkout main
git pull origin main
git checkout -b feature/short-task-name
```

## Save and publish work
```bash
git status
git add .
git commit -m "Add short description"
git push -u origin feature/short-task-name
```

Then open a Pull Request on GitHub:
- Base: `main`
- Compare: your feature branch
- Explain what changed and how you tested it.

## Update your branch
```bash
git checkout main
git pull origin main
git checkout feature/short-task-name
git merge main
```

Resolve conflicts carefully; do not overwrite another member's work without discussing it.
