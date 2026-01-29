package s

// Пример
// NPC: привет доходяга
// |- кто ты?             -> [WHO_YOU_ARE]
enum class DialogState {
    START,
    GREETING,
    OFFER_QUEST,

    ACCEPTED,
    REFUSED,

    QUEST_IN_PROGRESS,
    QUEST_COMPLETED,

    END
}