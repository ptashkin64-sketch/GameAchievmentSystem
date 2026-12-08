package com.example.gameachievementsystem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AchievementRepository {

    public static final String CATEGORY_SQL = "SQL";
    public static final String CATEGORY_CSHARP = "C#";
    public static final String CATEGORY_UNITY = "Unity";
    public static final String CATEGORY_BACKEND = "Backend";

    private static final List<Achievement> csharpAchievements =
            new ArrayList<>();
    private static final List<Achievement> sqlAchievements =
            new ArrayList<>();
    private static final List<Achievement> unityAchievements =
            new ArrayList<>();
    private static final List<Achievement> backendAchievements =
            new ArrayList<>();

    static {
        addCSharpAchievements();
        addSqlAchievements();
        addUnityAchievements();
        addBackendAchievements();
    }

    private static void addCSharpAchievements() {

        csharpAchievements.add(new Achievement(
                "csharp_01",
                "Первый шаг",
                "Проверь свои знания об алгоритмах.",
                "Лёгкий",
                "TEST",
                "Что такое алгоритм?",
                Arrays.asList(
                        "Набор случайных команд",
                        "Последовательность действий для решения задачи",
                        "Язык программирования",
                        "Компьютерная программа"
                ),
                "Последовательность действий для решения задачи",
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_02",
                "Три кита",
                "Назови три базовые алгоритмические конструкции.",
                "Лёгкий",
                "TEXT",
                "Напиши три базовые алгоритмические конструкции через запятую.",
                new ArrayList<>(),
                "следование, ветвление, цикл",
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_03",
                "Порядок имеет значение",
                "Составь последовательный алгоритм.",
                "Лёгкий",
                "PRACTICE",
                "Составь алгоритм приготовления чая из 5 последовательных действий. Запиши их в правильном порядке.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_04",
                "Что за блок?",
                "Изучи обозначения блок-схем.",
                "Лёгкий",
                "TEST",
                "Какой блок в блок-схеме обозначает условие?",
                Arrays.asList(
                        "Прямоугольник",
                        "Ромб",
                        "Овал",
                        "Стрелка"
                ),
                "Ромб",
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_05",
                "Начало положено",
                "Проверь знание блок-схем.",
                "Лёгкий",
                "TEXT",
                "Как называется графическое представление алгоритма с помощью специальных фигур?",
                new ArrayList<>(),
                "блок-схема",
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_06",
                "Условный оператор",
                "Проверь знания условных конструкций.",
                "Средний",
                "TEST",
                "Для чего используется конструкция IF?",
                Arrays.asList(
                        "Для создания переменной",
                        "Для проверки условия",
                        "Для повторения действий",
                        "Для вывода текста"
                ),
                "Для проверки условия",
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_07",
                "Сколько будет?",
                "Реши математическое выражение.",
                "Средний",
                "NUMBER",
                "Определи результат выражения:\n10 + 5 * 2 - 4",
                new ArrayList<>(),
                "16",
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_08",
                "Найди ошибку",
                "Разберись в работе циклов.",
                "Средний",
                "TEST",
                "Что произойдёт, если условие цикла никогда не станет ложным?",
                Arrays.asList(
                        "Программа завершится",
                        "Произойдёт ошибка компиляции",
                        "Возникнет бесконечный цикл",
                        "Переменная удалится"
                ),
                "Возникнет бесконечный цикл",
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_09",
                "Повторяй за мной",
                "Научись использовать циклы.",
                "Средний",
                "PRACTICE",
                "Напиши алгоритм, который выводит числа от 1 до 10 с помощью цикла.\nПроверка: программа должна вывести все числа от 1 до 10.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_10",
                "Чётное или нечётное?",
                "Проверь работу условного оператора.",
                "Средний",
                "PRACTICE",
                "Напиши алгоритм, который определяет, является ли введённое число чётным или нечётным.\nПроверка: использование остатка от деления на 2.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_11",
                "Охотник за максимумом",
                "Находи наибольшее значение.",
                "Продвинутый",
                "PRACTICE",
                "Напиши алгоритм, который находит наибольшее из трёх введённых чисел.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_12",
                "Сумматор",
                "Потренируйся работать с циклами и суммами.",
                "Продвинутый",
                "PRACTICE",
                "Создай программу, которая считает сумму всех чисел от 1 до N.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_13",
                "Обратный отсчёт",
                "Научись выполнять обратный отсчёт.",
                "Продвинутый",
                "PRACTICE",
                "Напиши программу, которая выводит числа от 10 до 1, а затем слово «Старт!».",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_14",
                "Вспомни термин",
                "Проверь знание алгоритмических терминов.",
                "Продвинутый",
                "TEXT",
                "Как называется переменная, которая используется для подсчёта количества повторений или элементов?",
                new ArrayList<>(),
                "счётчик",
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_15",
                "Таблица умножения",
                "Поработай с циклами и умножением.",
                "Продвинутый",
                "PRACTICE",
                "Напиши алгоритм вывода таблицы умножения на число 7.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_16",
                "Факториал",
                "Реши задачу с использованием цикла.",
                "Сложный",
                "PRACTICE",
                "Напиши программу, которая вычисляет факториал введённого числа N.\nНапример: 5! = 120.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_17",
                "Проверка простого числа",
                "Разберись с проверкой делителей числа.",
                "Сложный",
                "PRACTICE",
                "Создай алгоритм, определяющий, является ли введённое число простым.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_18",
                "Перевёртыш",
                "Потренируйся работать с цифрами числа.",
                "Сложный",
                "PRACTICE",
                "Напиши программу, которая переворачивает введённое целое положительное число.\nНапример: 12345 → 54321.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_19",
                "Поиск элемента",
                "Научись искать значения в массиве.",
                "Сложный",
                "PRACTICE",
                "Дан массив из 10 чисел. Напиши алгоритм, который находит позицию заданного пользователем числа.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_20",
                "Сортировщик",
                "Познакомься с сортировкой массивов.",
                "Сложный",
                "PRACTICE",
                "Напиши алгоритм сортировки массива из 5 чисел по возрастанию.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_21",
                "Логический гений",
                "Проверь знания логических операторов.",
                "Особый",
                "TEST",
                "Какое логическое выражение истинно, если A = true, B = false?",
                Arrays.asList(
                        "A && B",
                        "A || B",
                        "!A",
                        "A == B"
                ),
                "A || B",
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_22",
                "Угадай результат",
                "Проверь понимание работы цикла for.",
                "Особый",
                "NUMBER",
                "Определи, что выведет программа:\n\nint x = 5;\nfor (int i = 0; i < 3; i++)\n{\n    x += 2;\n}\nConsole.WriteLine(x);",
                new ArrayList<>(),
                "11",
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_23",
                "Алгоритмический детектив",
                "Найди и исправь ошибку в программе.",
                "Особый",
                "PRACTICE",
                "Исправь программу, которая должна находить сумму чисел от 1 до 5, но содержит ошибку:\n\nint sum = 0;\nfor (int i = 1; i < 5; i++)\n{\n    sum += i;\n}\nConsole.WriteLine(sum);\n\nЗадача: добиться правильного результата 15.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_24",
                "Мини-калькулятор",
                "Создай программу с четырьмя математическими операциями.",
                "Особый",
                "PRACTICE",
                "Создай калькулятор с четырьмя операциями: сложение, вычитание, умножение и деление. Предусмотри проверку деления на ноль.",
                new ArrayList<>(),
                null,
                10
        ));

        csharpAchievements.add(new Achievement(
                "csharp_25",
                "Архитектор алгоритмов",
                "Выполни финальное комплексное задание.",
                "Особый",
                "PRACTICE",
                "Создай программу, которая:\n\n1. Запрашивает имя пользователя.\n2. Запрашивает его возраст.\n3. Проверяет, достиг ли пользователь 18 лет.\n4. Выводит соответствующее сообщение.\n5. Предлагает повторить проверку.\n\nПроверка: ввод, вывод, условия и циклы должны работать вместе.",
                new ArrayList<>(),
                null,
                10
        ));
    }


    private static void addSqlAchievements() {

        sqlAchievements.add(new Achievement(
                "sql_01", "Знакомство с базами",
                "Проверь знания о базах данных.", "Лёгкий", "TEST",
                "Что такое база данных?",
                Arrays.asList("Программа для рисования", "Организованное хранилище данных", "Операционная система", "Язык программирования"),
                "Организованное хранилище данных", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_02", "Первый термин",
                "Изучи понятие системы управления базами данных.", "Лёгкий", "TEXT",
                "Как называется программа, предназначенная для создания, хранения и управления базами данных?",
                new ArrayList<>(), "СУБД", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_03", "Структура таблицы",
                "Проверь знания структуры таблиц.", "Лёгкий", "TEST",
                "Из чего состоит таблица базы данных?",
                Arrays.asList("Из файлов и папок", "Из строк и столбцов", "Из форм и отчётов", "Из классов и объектов"),
                "Из строк и столбцов", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_04", "Главный ключ",
                "Изучи назначение первичного ключа.", "Лёгкий", "TEXT",
                "Как называется поле, которое уникально идентифицирует каждую запись таблицы?",
                new ArrayList<>(), "Первичный ключ (Primary Key)", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_05", "Найди СУБД",
                "Распознай систему управления базами данных.", "Лёгкий", "TEST",
                "Какая из перечисленных программ является СУБД?",
                Arrays.asList("Photoshop", "Microsoft Word", "MySQL", "Paint"),
                "MySQL", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_06", "Язык запросов",
                "Проверь знание языка работы с реляционными базами данных.", "Средний", "TEXT",
                "Как называется язык, используемый для работы с реляционными базами данных?",
                new ArrayList<>(), "SQL", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_07", "Выведи всё!",
                "Проверь знание команды получения данных.", "Средний", "TEST",
                "Какой SQL-оператор используется для получения данных из таблицы?",
                Arrays.asList("DELETE", "SELECT", "UPDATE", "CREATE"),
                "SELECT", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_08", "Создатель таблиц",
                "Проверь знание создания таблиц.", "Средний", "TEST",
                "Какой оператор используется для создания новой таблицы?",
                Arrays.asList("CREATE TABLE", "SELECT TABLE", "INSERT TABLE", "DELETE TABLE"),
                "CREATE TABLE", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_09", "Добавь запись",
                "Добавь пользователя в таблицу Users.", "Средний", "PRACTICE",
                "Напиши SQL-запрос, который добавляет пользователя в таблицу Users.\nПоля:\nId = 1\nName = 'Ivan'\nAge = 18",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_10", "Найди пользователя",
                "Отбери пользователей по условию.", "Средний", "PRACTICE",
                "Напиши запрос, который выводит всех пользователей старше 18 лет из таблицы Users.\nПодсказка: используй WHERE.",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_11", "Изменение данных",
                "Проверь знание изменения существующих записей.", "Продвинутый", "TEST",
                "Какой оператор позволяет изменить существующие записи?",
                Arrays.asList("INSERT", "UPDATE", "CREATE", "SELECT"),
                "UPDATE", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_12", "Удаление записи",
                "Удали пользователя по идентификатору.", "Продвинутый", "PRACTICE",
                "Напиши запрос, который удаляет пользователя с Id = 5 из таблицы Users.",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_13", "Сортировщик данных",
                "Отсортируй пользователей по возрасту.", "Продвинутый", "PRACTICE",
                "Выведи всех пользователей из таблицы Users, отсортировав их по возрасту от меньшего к большему.",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_14", "Связи таблиц",
                "Изучи внешний ключ.", "Продвинутый", "TEXT",
                "Как называется ключ, который связывает одну таблицу с другой?",
                new ArrayList<>(), "Внешний ключ (Foreign Key)", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_15", "Посчитай записи",
                "Подсчитай количество пользователей.", "Продвинутый", "PRACTICE",
                "Напиши запрос, который подсчитывает общее количество пользователей в таблице Users.\nПодсказка: COUNT().",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_16", "Объединение таблиц",
                "Проверь знание объединения таблиц.", "Сложный", "TEST",
                "Какой оператор используется для объединения данных из нескольких таблиц по связанным полям?",
                Arrays.asList("JOIN", "DELETE", "GROUP", "CREATE"),
                "JOIN", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_17", "Группировка",
                "Сгруппируй пользователей по возрасту.", "Сложный", "PRACTICE",
                "Напиши запрос, который группирует пользователей по возрасту и подсчитывает количество пользователей каждого возраста.\nПодсказка: GROUP BY.",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_18", "Фильтр групп",
                "Отфильтруй сгруппированные результаты.", "Сложный", "PRACTICE",
                "Выведи только те возрастные группы, в которых количество пользователей больше 3.\nПодсказка: HAVING.",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_19", "Защита данных",
                "Проверь знание ограничения NOT NULL.", "Сложный", "TEST",
                "Для чего используется ограничение NOT NULL?",
                Arrays.asList("Запрещает повторение значений", "Запрещает пустые значения NULL", "Удаляет столбец", "Создаёт новую таблицу"),
                "Запрещает пустые значения NULL", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_20", "Нормализация",
                "Изучи нормализацию баз данных.", "Сложный", "TEXT",
                "Как называется процесс организации данных в базе для уменьшения избыточности и предотвращения аномалий?",
                new ArrayList<>(), "Нормализация", 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_21", "Мастер объединения",
                "Объедини данные пользователей и заказов.", "Особый", "PRACTICE",
                "Есть две таблицы:\nUsers (Id, Name)\nOrders (Id, UserId, Price)\n\nНапиши запрос, который выводит имя пользователя и стоимость его заказа, используя JOIN.",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_22", "Найди максимум",
                "Найди максимальную стоимость заказа.", "Особый", "PRACTICE",
                "Напиши запрос, который находит максимальную стоимость заказа в таблице Orders.\nПодсказка: MAX().",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_23", "Детектив SQL",
                "Исправь ошибки в SQL-запросе.", "Особый", "PRACTICE",
                "Найди и исправь ошибку в запросе:\nSELEC Name FORM Users WHERE Age > 18;\n\nПравильный результат: SELECT Name FROM Users WHERE Age > 18;",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_24", "Создатель базы",
                "Создай таблицу Achievements.", "Особый", "PRACTICE",
                "Создай таблицу Achievements со следующими полями:\nId — целое число, первичный ключ.\nName — строка до 100 символов, обязательное поле.\nPoints — целое число.\nIsCompleted — логическое значение.",
                new ArrayList<>(), null, 10
        ));

        sqlAchievements.add(new Achievement(
                "sql_25", "Архитектор баз данных",
                "Выполни финальное задание по проектированию базы данных.", "Особый", "PRACTICE",
                "Создай небольшую базу данных для игровой системы достижений.\nНеобходимо:\nСоздать таблицу Users.\nСоздать таблицу Games.\nСоздать таблицу Achievements.\nСоздать таблицу UserAchievements.\nНастроить первичные и внешние ключи.\nДобавить минимум 2 пользователя.\nДобавить минимум 2 игры.\nДобавить минимум 3 достижения.\nНаписать запрос для вывода достижений конкретного пользователя.",
                new ArrayList<>(), null, 10
        ));
    }


    private static void addUnityAchievements() {
        unityAchievements.add(new Achievement("unity_01", "Добро пожаловать!", "Узнай, что представляет собой Unity.", "Лёгкий", "TEST", "Что такое Unity?", Arrays.asList("Язык программирования", "Игровой движок", "Операционная система", "Графический редактор"), "Игровой движок", 10));
        unityAchievements.add(new Achievement("unity_02", "Язык разработчика", "Назови основной язык скриптов Unity.", "Лёгкий", "TEXT", "Какой основной язык программирования используется для написания скриптов в Unity?", new ArrayList<>(), "C#", 10));
        unityAchievements.add(new Achievement("unity_03", "Игровое пространство", "Изучи игровые сцены.", "Лёгкий", "TEST", "Что такое Scene в Unity?", Arrays.asList("Игровая сцена", "Скрипт персонажа", "Текстура объекта", "Звуковой файл"), "Игровая сцена", 10));
        unityAchievements.add(new Achievement("unity_04", "Главный объект", "Узнай основной объект игровой сцены.", "Лёгкий", "TEST", "Как называется основной объект, из которого строится игровая сцена?", Arrays.asList("Script", "GameObject", "Material", "Console"), "GameObject", 10));
        unityAchievements.add(new Achievement("unity_05", "Найди окно", "Познакомься с окнами редактора Unity.", "Лёгкий", "TEST", "В каком окне отображается игровая сцена в процессе редактирования?", Arrays.asList("Console", "Inspector", "Scene", "Project"), "Scene", 10));
        unityAchievements.add(new Achievement("unity_06", "Окно свойств", "Изучи назначение Inspector.", "Средний", "TEST", "Для чего предназначено окно Inspector?", Arrays.asList("Для просмотра свойств выбранного объекта", "Для запуска браузера", "Для создания новых сцен", "Для просмотра звуков"), "Для просмотра свойств выбранного объекта", 10));
        unityAchievements.add(new Achievement("unity_07", "Склад ресурсов", "Найди окно ресурсов проекта.", "Средний", "TEXT", "Как называется окно, в котором хранятся файлы проекта: текстуры, модели, скрипты и звуки?", new ArrayList<>(), "Project", 10));
        unityAchievements.add(new Achievement("unity_08", "Игровой просмотр", "Разберись с окном Game.", "Средний", "TEST", "Какое окно показывает, как игра будет выглядеть для игрока?", Arrays.asList("Scene", "Game", "Hierarchy", "Inspector"), "Game", 10));
        unityAchievements.add(new Achievement("unity_09", "Иерархия объектов", "Изучи список объектов сцены.", "Средний", "TEXT", "Как называется окно, в котором отображается список всех объектов текущей сцены?", new ArrayList<>(), "Hierarchy", 10));
        unityAchievements.add(new Achievement("unity_10", "Запуск игры", "Найди кнопку запуска игрового режима.", "Средний", "TEST", "Какая кнопка запускает игровой режим в редакторе Unity?", Arrays.asList("Pause", "Play", "Stop", "Build"), "Play", 10));
        unityAchievements.add(new Achievement("unity_11", "Компонентная система", "Узнай, из чего формируется поведение GameObject.", "Продвинутый", "TEST", "Как в Unity называются дополнительные элементы, которые определяют свойства и поведение GameObject?", Arrays.asList("Компоненты", "Папки", "Сцены", "Текстуры"), "Компоненты", 10));
        unityAchievements.add(new Achievement("unity_12", "Позиция объекта", "Изучи компонент Transform.", "Продвинутый", "TEXT", "Как называется компонент, отвечающий за позицию, поворот и масштаб объекта?", new ArrayList<>(), "Transform", 10));
        unityAchievements.add(new Achievement("unity_13", "Физическое тело", "Познакомься с физическим компонентом Rigidbody.", "Продвинутый", "TEST", "Какой компонент позволяет объекту взаимодействовать с физической системой Unity как физическое тело?", Arrays.asList("Animator", "Rigidbody", "Camera", "AudioSource"), "Rigidbody", 10));
        unityAchievements.add(new Achievement("unity_14", "Столкновение", "Узнай назначение Collider.", "Продвинутый", "TEXT", "Как называется компонент, определяющий физическую форму объекта для обнаружения столкновений?", new ArrayList<>(), "Collider", 10));
        unityAchievements.add(new Achievement("unity_15", "Глаза игрока", "Изучи компонент камеры.", "Продвинутый", "TEST", "Какой компонент отвечает за отображение игрового мира с определённой точки обзора?", Arrays.asList("Light", "Camera", "Rigidbody", "Canvas"), "Camera", 10));
        unityAchievements.add(new Achievement("unity_16", "Свет в игре", "Изучи компонент освещения.", "Сложный", "TEST", "Какой компонент отвечает за освещение объектов?", Arrays.asList("Light", "AudioSource", "Collider", "Transform"), "Light", 10));
        unityAchievements.add(new Achievement("unity_17", "Визуальная оболочка", "Узнай, что определяет внешний вид поверхности.", "Сложный", "TEXT", "Как называется ресурс, определяющий внешний вид поверхности объекта: цвет, текстуру и другие визуальные свойства?", new ArrayList<>(), "Material", 10));
        unityAchievements.add(new Achievement("unity_18", "Игровой интерфейс", "Познакомься с Canvas.", "Сложный", "TEST", "Как называется основной объект, используемый для создания пользовательского интерфейса в Unity?", Arrays.asList("Rigidbody", "Canvas", "Terrain", "Animator"), "Canvas", 10));
        unityAchievements.add(new Achievement("unity_19", "Оживление персонажа", "Изучи компонент Animator.", "Сложный", "TEST", "Какой компонент используется для управления анимациями объекта?", Arrays.asList("Collider", "Animator", "Camera", "Light"), "Animator", 10));
        unityAchievements.add(new Achievement("unity_20", "Звуковое сопровождение", "Узнай компонент воспроизведения звука.", "Сложный", "TEXT", "Как называется компонент, который воспроизводит аудиофайлы в Unity?", new ArrayList<>(), "AudioSource", 10));
        unityAchievements.add(new Achievement("unity_21", "Скриптовая логика", "Проверь знание методов Unity.", "Сложный", "TEST", "Какой метод вызывается Unity один раз при первом запуске скрипта?", Arrays.asList("Update()", "FixedUpdate()", "Start()", "LateUpdate()"), "Start()", 10));
        unityAchievements.add(new Achievement("unity_22", "Постоянное обновление", "Разберись с методом Update.", "Сложный", "TEST", "Какой метод вызывается каждый кадр, пока активен соответствующий скрипт и его объект?", Arrays.asList("Start()", "Update()", "Awake()", "OnDestroy()"), "Update()", 10));
        unityAchievements.add(new Achievement("unity_23", "Физический расчёт", "Изучи FixedUpdate.", "Эксперт", "TEST", "Какой метод предназначен для выполнения логики, связанной с физикой, с фиксированным временным шагом?", Arrays.asList("Update()", "Start()", "FixedUpdate()", "LateUpdate()"), "FixedUpdate()", 10));
        unityAchievements.add(new Achievement("unity_24", "Поиск объекта", "Узнай способ поиска объекта по имени.", "Эксперт", "TEST", "Какой метод Unity позволяет найти объект по его имени?", Arrays.asList("GetObject()", "FindObject()", "GameObject.Find()", "SearchGame()"), "GameObject.Find()", 10));
        unityAchievements.add(new Achievement("unity_25", "Родитель и потомок", "Изучи отношения объектов в иерархии.", "Эксперт", "TEXT", "Как называется отношение, при котором один GameObject находится внутри другого в иерархии?", new ArrayList<>(), "Parent-Child (родительский и дочерний объект)", 10));
        unityAchievements.add(new Achievement("unity_26", "Префабы", "Познакомься с Prefab.", "Эксперт", "TEST", "Что такое Prefab в Unity?", Arrays.asList("Сохранённый шаблон игрового объекта", "Тип освещения", "Система физики", "Вид камеры"), "Сохранённый шаблон игрового объекта", 10));
        unityAchievements.add(new Achievement("unity_27", "Обнаружение триггера", "Изучи обработку входа в триггер.", "Эксперт", "TEST", "Какой метод вызывается при входе другого Collider в триггерный Collider?", Arrays.asList("OnCollisionEnter()", "OnTriggerEnter()", "OnObjectEnter()", "OnTriggerStart()"), "OnTriggerEnter()", 10));
        unityAchievements.add(new Achievement("unity_28", "Контроллер персонажа", "Узнай компонент перемещения персонажа.", "Эксперт", "TEXT", "Как называется встроенный компонент Unity, предназначенный для управления перемещением персонажа с помощью специального контроллера?", new ArrayList<>(), "CharacterController", 10));
        unityAchievements.add(new Achievement("unity_29", "Система частиц", "Познакомься с Particle System.", "Эксперт", "TEST", "Какой инструмент используется для создания эффектов дыма, огня, искр и пыли?", Arrays.asList("Particle System", "Animator", "Canvas", "NavMesh"), "Particle System", 10));
        unityAchievements.add(new Achievement("unity_30", "Навигация", "Изучи назначение NavMesh.", "Эксперт", "TEST", "Для чего используется NavMesh?", Arrays.asList("Для создания музыкальных эффектов", "Для организации навигации и поиска пути персонажами", "Для настройки освещения", "Для создания текстур"), "Для организации навигации и поиска пути персонажами", 10));
        unityAchievements.add(new Achievement("unity_31", "Сборка проекта", "Узнай, как создаётся готовая версия игры.", "Эксперт", "TEST", "Как называется процесс создания готовой версии игры для запуска вне редактора Unity?", Arrays.asList("Rendering", "Building", "Animation", "Debugging"), "Building", 10));
        unityAchievements.add(new Achievement("unity_32", "Финальный экзамен", "Проверь знания инструментов создания окружения.", "Эксперт", "TEST", "Как называется инструмент Unity, который позволяет создавать игровые сцены и окружение с использованием рельефа, холмов, долин и текстур земли?", Arrays.asList("ProBuilder", "Terrain", "Animator", "Sprite Renderer"), "Terrain", 10));
    }

    private static void addBackendAchievements() {
        backendAchievements.add(new Achievement(
                "backend_01", "Что такое Backend?",
                "Познакомься с серверной частью приложения.", "Лёгкий", "TEST",
                "Что представляет собой Backend?",
                Arrays.asList("Внешний дизайн сайта", "Серверная часть приложения", "Графический редактор", "Пользовательский интерфейс"),
                "Серверная часть приложения", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_02", "Серверная сторона",
                "Узнай, что такое сервер.", "Лёгкий", "TEXT",
                "Как называется компьютер или программа, предоставляющая ресурсы и данные другим устройствам?",
                new ArrayList<>(), "Сервер", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_03", "Кто с кем общается?",
                "Изучи клиент-серверную архитектуру.", "Лёгкий", "TEST",
                "Как называется архитектура, в которой клиент отправляет запросы серверу, а сервер возвращает ответы?",
                Arrays.asList("MVC", "Клиент-серверная архитектура", "ООП", "Компиляция"),
                "Клиент-серверная архитектура", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_04", "Язык общения",
                "Познакомься с понятием API.", "Лёгкий", "TEXT",
                "Как называется набор правил и методов, позволяющий разным программам взаимодействовать друг с другом?",
                new ArrayList<>(), "API", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_05", "HTTP-протокол",
                "Узнай назначение HTTP.", "Средний", "TEST",
                "Для чего используется протокол HTTP?",
                Arrays.asList("Для обработки графики", "Для передачи данных между клиентом и сервером", "Для создания анимации", "Для хранения файлов на компьютере"),
                "Для передачи данных между клиентом и сервером", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_06", "Получение данных",
                "Проверь знание HTTP-методов.", "Средний", "TEST",
                "Какой HTTP-метод обычно используется для получения информации с сервера?",
                Arrays.asList("POST", "DELETE", "GET", "PATCH"), "GET", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_07", "Отправка информации",
                "Разберись с отправкой данных на сервер.", "Средний", "TEST",
                "Какой HTTP-метод обычно применяется для отправки данных и создания нового ресурса?",
                Arrays.asList("GET", "POST", "HEAD", "OPTIONS"), "POST", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_08", "Формат данных",
                "Познакомься с форматом JSON.", "Средний", "TEXT",
                "Как называется популярный текстовый формат обмена данными, использующий пары «ключ — значение»?",
                new ArrayList<>(), "JSON", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_09", "Код ответа",
                "Изучи HTTP-статусы.", "Продвинутый", "TEST",
                "Что означает HTTP-статус 404?",
                Arrays.asList("Успешный запрос", "Ошибка сервера", "Ресурс не найден", "Доступ запрещён"),
                "Ресурс не найден", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_10", "База на сервере",
                "Узнай, зачем Backend нужна база данных.", "Продвинутый", "TEST",
                "Для чего Backend использует базу данных?",
                Arrays.asList("Для изменения дизайна сайта", "Для хранения и получения информации", "Для создания изображений", "Для воспроизведения видео"),
                "Для хранения и получения информации", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_11", "Вход в систему",
                "Изучи проверку личности пользователя.", "Продвинутый", "TEXT",
                "Как называется процесс проверки личности пользователя по логину, паролю или другим учётным данным?",
                new ArrayList<>(), "Аутентификация", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_12", "Права доступа",
                "Разберись в различии аутентификации и авторизации.", "Сложный", "TEST",
                "Чем авторизация отличается от аутентификации?",
                Arrays.asList("Авторизация определяет права доступа пользователя", "Авторизация проверяет скорость интернета", "Аутентификация создаёт базу данных", "Различий между ними нет"),
                "Авторизация определяет права доступа пользователя", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_13", "Защита паролей",
                "Проверь знания безопасного хранения паролей.", "Сложный", "TEST",
                "Какой подход рекомендуется использовать для безопасного хранения пользовательских паролей?",
                Arrays.asList("Хранить в обычном текстовом виде", "Использовать обратимое шифрование без необходимости", "Использовать специальное хеширование с солью", "Хранить только в файле конфигурации"),
                "Использовать специальное хеширование с солью", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_14", "Посредник запросов",
                "Познакомься с Middleware.", "Сложный", "TEXT",
                "Как называется программный компонент, который может обрабатывать запрос до передачи его основному обработчику, например проверять авторизацию?",
                new ArrayList<>(), "Middleware", 10
        ));

        backendAchievements.add(new Achievement(
                "backend_15", "Архитектор сервера",
                "Проверь знания архитектурных стилей API.", "Особый", "TEST",
                "Как называется архитектурный стиль разработки API, который использует ресурсы, HTTP-методы и стандартные HTTP-механизмы взаимодействия?",
                Arrays.asList("SOAP", "REST", "FTP", "SMTP"), "REST", 10
        ));
    }

    public static List<Achievement> getSqlAchievements() {
        return new ArrayList<>(sqlAchievements);
    }

    public static List<Achievement> getCSharpAchievements() {
        return new ArrayList<>(csharpAchievements);
    }

    public static List<Achievement> getUnityAchievements() {
        return new ArrayList<>(unityAchievements);
    }

    public static List<Achievement> getBackendAchievements() {
        return new ArrayList<>(backendAchievements);
    }

    public static List<Achievement> getAllAchievements() {
        List<Achievement> all = new ArrayList<>();
        all.addAll(sqlAchievements);
        all.addAll(csharpAchievements);
        all.addAll(unityAchievements);
        all.addAll(backendAchievements);
        return all;
    }

    public static Achievement getAchievementById(String id) {
        for (Achievement achievement : csharpAchievements) {
            if (achievement.getId().equals(id)) {
                return achievement;
            }
        }

        for (Achievement achievement : sqlAchievements) {
            if (achievement.getId().equals(id)) {
                return achievement;
            }
        }

        for (Achievement achievement : unityAchievements) {
            if (achievement.getId().equals(id)) {
                return achievement;
            }
        }

        for (Achievement achievement : backendAchievements) {
            if (achievement.getId().equals(id)) {
                return achievement;
            }
        }

        return null;
    }
}