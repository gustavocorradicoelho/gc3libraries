package br.com.gc3ti.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class DateTimeUtils {

    /**
     * Verifica se a data é hoje.
     */
    public static boolean isToday(LocalDate date) {
        if (date == null) {
            return false;
        }
        return LocalDate.now().equals(date);
    }

    /**
     * Retorna a diferença em dias entre duas datas.
     */
    public static long daysBetween(LocalDate start, LocalDate end) {
        if (start == null || end == null) {
            return 0;
        }
        return ChronoUnit.DAYS.between(start, end);
    }

    /**
     * Soma dias a uma data.
     */
    public static LocalDate addDays(LocalDate date, int days) {
        if (date == null) {
            return null;
        }
        return date.plusDays(days);
    }

    /**
     * Verifica se a data cai em sábado ou domingo.
     */
    public static boolean isWeekend(LocalDate date) {
        if (date == null) {
            return false;
        }
        DayOfWeek day = date.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    /**
     * verifica se o ano é bissexto
     *
     * @param date
     * @return
     */
    public static boolean isLeapYear(LocalDate date) {
        return date != null && date.isLeapYear();
    }

    /**
     * retorna o primeiro dia da semana, considerando o primeiro dia como segunda feira.
     * não considera feriados
     *
     * @param date
     * @return
     */
    public static LocalDate startOfWeek(LocalDate date) {
        return date == null ? null : date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    }

    /**
     * retorna o ultimo dia útil da semana, considerando o ultimo dia como sexta feira.
     * não considera feriádos
     *
     * @param date
     * @return
     */
    public static LocalDate endOfWeek(LocalDate date) {
        return date == null ? null : date.with(TemporalAdjusters.nextOrSame(DayOfWeek.FRIDAY));
    }

    /**
     * retorna o primeiro dia do mês
     *
     * @param date
     * @return
     */
    public static LocalDate startOfMonth(LocalDate date) {
        return date == null ? null : date.with(TemporalAdjusters.firstDayOfMonth());
    }

    /**
     * retorna o último dia do mês
     *
     * @param date
     * @return
     */
    public static LocalDate endOfMonth(LocalDate date) {
        return date == null ? null : date.with(TemporalAdjusters.lastDayOfMonth());
    }

    /**
     * retorna quantos dias tem o mês da data
     *
     * @param date
     * @return
     */
    public static int daysInMonth(LocalDate date) {
        return date == null ? 0 : date.lengthOfMonth();
    }

    /**
     * verifica se a data é anterior a hoje
     *
     * @param date
     * @return
     */
    public static boolean isBeforeToday(LocalDate date) {
        return date != null && date.isBefore(LocalDate.now());
    }

    /**
     * verifica se a data é posterior a hoje
     *
     * @param date
     * @return
     */
    public static boolean isAfterToday(LocalDate date) {
        return date != null && date.isAfter(LocalDate.now());
    }

    /**
     * retorna o próximo dia útil da semana.
     * não considera feriados
     *
     * @param date
     * @return
     */
    public static LocalDate nextWeekday(LocalDate date) {
        if (date == null) {
            return null;
        }
        LocalDate next = date.plusDays(1);
        DayOfWeek dow = date.getDayOfWeek();
        while (dow == DayOfWeek.SATURDAY || dow == DayOfWeek.SUNDAY) {
            next = next.plusDays(1);
            dow = next.getDayOfWeek();
        }
        return next;
    }

    /**
     * retorna o sabado da semana da data
     *
     * @param date
     * @return
     */
    public static LocalDate saturdayOfWeek(LocalDate date) {
        return date == null ? null : date.with(TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY));
    }

    /**
     * retorna o domingo da semana da data
     *
     * @param date
     * @return
     */
    public static LocalDate sundayOfWeek(LocalDate date) {
        return date == null ? null : date.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
    }

    /**
     * retorna o primeiro dia do ano
     *
     * @param date
     * @return
     */
    public static LocalDate startOfYear(LocalDate date) {
        return date == null ? null : date.with(TemporalAdjusters.firstDayOfYear());
    }

    /**
     * retorna o último dia do ano
     *
     * @param date
     * @return
     */
    public static LocalDate endOfYear(LocalDate date) {
        return date == null ? null : date.with(TemporalAdjusters.lastDayOfYear());
    }

    /**
     * verifica se as duas datas são iguais
     *
     * @param d1
     * @param d2
     * @return
     */
    public static boolean isSameDay(LocalDate d1, LocalDate d2) {
        return d1 != null && d2 != null && d1.isEqual(d2);
    }

    /**
     * retorna a diferença em meses
     *
     * @param start
     * @param end
     * @return
     */
    public static long monthsBetween(LocalDate start, LocalDate end) {
        if (start == null || end == null) {
            return 0;
        }
        return ChronoUnit.MONTHS.between(start, end);
    }

    /**
     * retorna a diferença em anos
     *
     * @param start
     * @param end
     * @return
     */
    public static long yearsBetween(LocalDate start, LocalDate end) {
        if (start == null || end == null) {
            return 0;
        }
        return ChronoUnit.YEARS.between(start, end);
    }

    /**
     * verifica se hoje é aniversário da data fornecida
     *
     * @param birthDate
     * @return
     */
    public static boolean isBirthday(LocalDate birthDate) {
        if (birthDate == null) {
            return false;
        }
        LocalDate hoje = LocalDate.now();
        return birthDate.getMonth() == hoje.getMonth() &&
                birthDate.getDayOfMonth() == hoje.getDayOfMonth();
    }

    /**
     * retorna o início do dia 00:00:00
     *
     * @param date
     * @return
     */
    public static LocalDateTime startOfDay(LocalDateTime date) {
        return date == null ? null : date.toLocalDate().atStartOfDay();
    }

    /**
     * retorna o final do dia 23:59:59.999999999
     *
     * @param date
     * @return
     */
    public static LocalDateTime endOfDay(LocalDateTime date) {
        return date == null ? null : date.toLocalDate()
                .atTime(23, 59, 59, 999_999_999);
    }

    /**
     * diferença em horas
     *
     * @param start
     * @param end
     * @return
     */
    public static long hoursBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            return 0;
        }
        return ChronoUnit.HOURS.between(start, end);
    }

    /**
     * diferença em minutos
     *
     * @param start
     * @param end
     * @return
     */
    public static long minutesBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            return 0;
        }
        return ChronoUnit.MINUTES.between(start, end);
    }

    /**
     * zera minutos e segundos
     *
     * @param date
     * @return
     */
    public static LocalDateTime truncateToHour(LocalDateTime date) {
        return date == null ? null : date.withMinute(0).withSecond(0).withNano(0);
    }

    /**
     * verifica se está de madrugada
     *
     * @param date
     * @return
     */
    private static boolean isEarlyMonging(LocalDateTime date) {
        return date != null && date.getHour() < 6;
    }

    /**
     * verifica se está de manhã
     *
     * @param date
     * @return
     */
    public static boolean isMorning(LocalDateTime date) {
        return date != null && date.getHour() >= 6 && date.getHour() < 12;
    }

    /**
     * verifica sse está de tarde
     *
     * @param date
     * @return
     */
    public static boolean isAfternoon(LocalDateTime date) {
        return date != null && date.getHour() >= 12 && date.getHour() < 18;
    }

    /**
     * verifica se está de noite
     *
     * @param date
     * @return
     */
    public static boolean isEvening(LocalDateTime date) {
        return date != null && date.getHour() >= 18;
    }

    /**
     * adiciona minutos a data
     *
     * @param date
     * @param minutes
     * @return
     */
    public static LocalDateTime addMinutes(LocalDateTime date, int minutes) {
        return date == null ? null : date.plusMinutes(minutes);
    }

    /**
     * adiciona horas a data
     *
     * @param date
     * @param hours
     * @return
     */
    public static LocalDateTime addHours(LocalDateTime date, int hours) {
        return date == null ? null : date.plusHours(hours);
    }

    /**
     * Verifica se uma data/hora está dentro de um intervalo.
     *
     * @param target
     * @param start
     * @param end
     * @return
     */
    public static boolean betweenInclusive(LocalDateTime target, LocalDateTime start, LocalDateTime end) {
        return target != null && start != null && end != null &&
                (!target.isBefore(start) && !target.isAfter(end));
    }

    /**
     * Retorna a data/hora ajustada para meia-noite.
     *
     * @param date
     * @return
     */
    public static LocalDateTime atMidnight(LocalDateTime date) {
        return date == null ? null : date.toLocalDate().atTime(LocalTime.MIDNIGHT);
    }

    /**
     * Retorna a data/hora ajustada para meio-dia.
     *
     * @param date
     * @return
     */
    public static LocalDateTime atNoon(LocalDateTime date) {
        return date == null ? null : date.toLocalDate().atTime(LocalTime.NOON);
    }

    /**
     * verifica se é meia noite da data e hora informada
     *
     * @param date
     * @return
     */
    public static boolean isMidnight(LocalDateTime date) {
        return date != null && date.getHour() == 0;
    }

    /**
     * verifica se é meio dia da data e hora informada
     *
     * @param date
     * @return
     */
    public static boolean isNoon(LocalDateTime date) {
        return date != null && date.getHour() == 12;
    }

    /**
     * segundos entre as datas e horas informadas
     *
     * @param start
     * @param end
     * @return
     */
    public static long secondsBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            return 0;
        }
        return ChronoUnit.SECONDS.between(start, end);
    }

    /**
     * nanosegundos entre as datas e horas informadas
     *
     * @param start
     * @param end
     * @return
     */
    public static long nanosBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            return 0;
        }
        return ChronoUnit.NANOS.between(start, end);
    }

    /**
     * decas entre as datas e horas informadas
     *
     * @param start
     * @param end
     * @return
     */
    public static long decadesBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            return 0;
        }
        return ChronoUnit.DECADES.between(start, end);
    }

    /**
     * séculos entre as datas e horas informadas
     *
     * @param start
     * @param end
     * @return
     */
    public static long centuriesBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            return 0;
        }
        return ChronoUnit.CENTURIES.between(start, end);
    }

    /**
     * milenios entre as datas e horas informadas
     *
     * @param start
     * @param end
     * @return
     */
    public static long milleniumsBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            return 0;
        }
        return ChronoUnit.MILLENNIA.between(start, end);
    }

    /**
     * retorna em qual trimestre do ano a data está
     *
     * @param date
     * @return
     */
    public static int quarterOfYear(LocalDateTime date) {
        if (date == null) {
            return 0;
        }
        int month = date.getMonthValue();
        return ((month - 1) / 3) + 1;
    }

    /**
     * retorna o número de semandas no ano (ISO-8601)
     *
     * @param date
     * @return
     */
    public static int weekOfYear(LocalDateTime date) {
        return date == null ? 0 : date.get(java.time.temporal.IsoFields.WEEK_OF_WEEK_BASED_YEAR);
    }

    /**
     * calcula a idade em anos a partir de uma data de nascimento
     *
     * @param birthDate
     * @return
     */
    public static int ageInYears(LocalDateTime birthDate) {
        if (birthDate == null) {
            return 0;
        }
        return (int) ChronoUnit.YEARS.between(birthDate.toLocalDate(), LocalDate.now());
    }

    /**
     * arredonda para a hora e minuto mais próxima
     *
     * @param date
     * @return
     */
    public static LocalDateTime roundToNearestHour(LocalDateTime date) {
        if (date == null) {
            return null;
        }
        int minute = date.getMinute();
        if (minute >= 30) {
            return date.plusHours(1).withMinute(0).withSecond(0).withNano(0);
        } else {
            return date.withMinute(0).withSecond(0).withNano(0);
        }
    }

    /**
     * Verifica se a data/hora está dentro do horário comercial definido.
     *
     * @param date
     * @param startHour
     * @param endHour
     * @return
     */
    public static boolean isWorkHours(LocalDateTime date, int startHour, int endHour) {
        if (date == null) {
            return false;
        }
        int hour = date.getHour();
        return hour >= startHour && hour < endHour && !isWeekend(date.toLocalDate());
    }


}
