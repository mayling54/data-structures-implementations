public void backtrack(State currentState, int decisionPoint) {
    // Base case: reached a complete solution
    if (isComplete(currentState, decisionPoint)) {
        processSolution(currentState);
        return;
    }

    // Recursive case: try all possible choices at this decision point
    for (Choice choice : possibleChoices(decisionPoint)) {
        // 1. CHOOSE: Make a decision
        makeChoice(currentState, choice);

        // 2. RECURSE: Explore with this choice
        backtrack(currentState, decisionPoint + 1);

        // 3. UNDO: Restore state for next iteration
        undoChoice(currentState, choice);
    }
}
