package s

// Примерная структура событий и состояний

sealed class QuestState {
    object Start : QuestState()
    object MeetBrBr : QuestState()
    object ChoiceAgreeOrRefuse : QuestState()
    object GoToForest : QuestState()
    object ChestLocked : QuestState()
    object ChestOpened : QuestState()
    object ReturnHome : QuestState()
    object End : QuestState()
}

sealed class GameEvent {
    data class MeetBrBrEvent(val playerId: String) : GameEvent()
    data class MakeChoiceEvent(val playerId: String, val choice: String) : GameEvent()
    data class FindChestEvent(val playerId: String) : GameEvent()
    data class FindKeyEvent(val playerId: String) : GameEvent()
    data class TakeTreasureEvent(val playerId: String) : GameEvent()
}

fun handleQuest(currentState: QuestState, event: GameEvent): QuestState {
    return when (currentState) {
        is QuestState.Start -> when (event) {
            is GameEvent.MeetBrBrEvent -> QuestState.MeetBrBr
            else -> currentState
        }
        is QuestState.MeetBrBr -> when (event) {
            is GameEvent.MakeChoiceEvent -> {
                if (event.choice == "agree") QuestState.GoToForest
                else QuestState.End
            }
            else -> currentState
        }
        is QuestState.GoToForest -> when (event) {
            is GameEvent.FindChestEvent -> QuestState.ChestLocked
            else -> currentState
        }
        is QuestState.ChestLocked -> when (event) {
            is GameEvent.FindKeyEvent -> QuestState.ChestOpened
            else -> currentState
        }
        is QuestState.ChestOpened -> when (event) {
            is GameEvent.TakeTreasureEvent -> QuestState.ReturnHome
            else -> currentState
        }
        is QuestState.ReturnHome -> QuestState.End
        else -> currentState
    }
}

// Демонстрация
fun main() {
    var state = QuestState.Start as QuestState
    println("1. Начало: $state")

    state = handleQuest(state, GameEvent.MeetBrBrEvent("player1"))
    println("2. Встретил Бр-бр: $state")

    state = handleQuest(state, GameEvent.MakeChoiceEvent("player1", "agree"))
    println("3. Выбор 'согласиться': $state")

    state = handleQuest(state, GameEvent.FindChestEvent("player1"))
    println("4. Нашёл сундук: $state")

    state = handleQuest(state, GameEvent.FindKeyEvent("player1"))
    println("5. Нашёл ключ: $state")

    state = handleQuest(state, GameEvent.TakeTreasureEvent("player1"))
    println("6. Взял сокровище: $state")

    println("7. Возвращение домой -> Конец: ${handleQuest(state, GameEvent.MeetBrBrEvent("player1"))}")
}
//Итог по квесту:

//Состояний: 7 (Start, MeetBrBr, ChoiceAgreeOrRefuse (логически), GoToForest, ChestLocked, ChestOpened, ReturnHome, End)

//Событий: 5 (MeetBrBrEvent, MakeChoiceEvent, FindChestEvent, FindKeyEvent, TakeTreasureEvent)

//Выбор: 1 (согласиться/отказаться)