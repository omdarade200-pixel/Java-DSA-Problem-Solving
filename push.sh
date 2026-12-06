
#!/bin/bash

# Move to the script's directory
cd "$(dirname "$0")" || exit 1

# Check commit message
if [ -z "$1" ]; then
    echo "Usage: ./push.sh \"Your commit message\""
    exit 1
fi

echo "Checking Git status..."

# Check for changes
if [ -z "$(git status --porcelain)" ]; then
    echo "No changes to upload."
    exit 0
fi

# Stage changes
git add .

# Create commit
git commit -m "$1" || exit 1

# Push to GitHub
git push origin HEAD:main || exit 1

echo "Successfully pushed to GitHub!"
