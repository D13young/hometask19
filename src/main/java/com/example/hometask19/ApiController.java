package com.example.hometask19;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Random;

@RestController
public class ApiController {

    private final Random random = new Random();

    private final String[] quotes = {
            "Успех — это способность идти от неудачи к неудаче, не теряя энтузиазма. — Уинстон Черчилль",
            "Не жди. Время никогда не будет подходящим. — Наполеон Хилл",
            "Единственный способ сделать великую работу — любить то, что ты делаешь. — Стив Джобс",
            "Ваше время ограничено, не тратьте его, живя чужой жизнью. — Стив Джобс",
            "Лучшее время, чтобы посадить дерево, было 20 лет назад. Второе лучшее время — сейчас. — Китайская пословица",
            "Сложности — это то, что делает жизнь интересной. Преодоление их — это то, что делает жизнь значимой. — Джошуа Дж. Марион",
            "Не бойтесь отказываться от хорошего ради великого. — Джон Д. Рокфеллер",
            "Сегодня ты сделаешь то, что другие не хотят — завтра ты будешь жить так, как другие не могут. — Джерри Райс",
            "Если хочешь лететь высоко, откажись от всего, что тянет тебя вниз. — Аноним",
            "Смелость — это не отсутствие страха, а способность двигаться вперёд, несмотря на него."
    };

    @GetMapping("/day-of-week")
    public String getCurrentDayOfWeek() {
        DayOfWeek dayOfWeek = LocalDate.now().getDayOfWeek();
        return switch (dayOfWeek) {
            case MONDAY -> "Понедельник";
            case TUESDAY -> "Вторник";
            case WEDNESDAY -> "Среда";
            case THURSDAY -> "Четверг";
            case FRIDAY -> "Пятница";
            case SATURDAY -> "Суббота";
            case SUNDAY -> "Воскресенье";
        };
    }

    @GetMapping("/random-number")
    public int getRandomNumber() {
        return random.nextInt(1000);
    }

    @GetMapping("/random-quote")
    public String getRandomQuote() {
        int index = random.nextInt(quotes.length);
        return quotes[index];
    }

}