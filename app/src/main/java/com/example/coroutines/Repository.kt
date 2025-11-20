package com.example.coroutines

class Repository {


    fun calculateFlames(name1: String, name2: String): ResultModel {

        // 1. Remove spaces and convert to lowercase
        val s1 = name1.replace(" ", "").lowercase()
        val s2 = name2.replace(" ", "").lowercase()

        // 2. Convert to mutable lists
        val list1 = s1.toMutableList()
        val list2 = s2.toMutableList()

        // 3. Remove common letters
        val copy = list1.toList()
        for (c in copy) {
            if (list2.contains(c)) {
                list1.remove(c)
                list2.remove(c)
            }
        }

        // 4. Count remaining letters
        val remaining = list1.size + list2.size

        // Edge case: No remaining letters → S (Siblings)
        if (remaining == 0) {
            return ResultModel(
                result = "Siblings",
                explanation = "Both names share all letters equally. FLAMES gives S → Siblings."
            )
        }

        // 5. FLAMES elimination
        val flames = mutableListOf('F', 'L', 'A', 'M', 'E', 'S')
        var index = 0

        while (flames.size > 1) {
            index = (index + remaining - 1) % flames.size
            flames.removeAt(index)
        }

        val finalChar = flames.first()

        // 6. Meaning mapping
        return when (finalChar) {
            'F' -> ResultModel("Friends", "You two share a nice friendship bond.")
            'L' -> ResultModel("Love", "Strong romantic attraction is possible.")
            'A' -> ResultModel("Affection", "There is mutual affection and warmth.")
            'M' -> ResultModel("Marriage", "A long-term committed connection.")
            'E' -> ResultModel("Enemies", "There can be clashes or misunderstandings.")
            'S' -> ResultModel("Siblings", "A familiar, brother-sister type bond.")
            else -> ResultModel("Unknown", "Something went wrong.")
        }
    }
}
