package com.alad.app.core.network

/** Prompt guidance for the selected Arabic output variety. Model adherence is not guaranteed. */
internal object ArabicDialectInstructions {
    fun forDialect(value: String): String = when (value.trim().lowercase()) {
        "iraqi", "iraqi arabic", "العراقية", "عراقي" -> "Use natural Iraqi Arabic (اللهجة العراقية) only. Prefer everyday Iraqi vocabulary and phrasing; do not drift into Egyptian, Levantine, Gulf, or Modern Standard Arabic."
        "egyptian", "egyptian arabic", "المصرية", "مصري" -> "Use natural Egyptian Arabic only; do not mix other dialects."
        "levantine", "levantine arabic", "الشامية", "شامي" -> "Use natural Levantine Arabic only; do not mix other dialects."
        "syrian", "syrian arabic", "السورية", "سوري" -> "Use natural Syrian Arabic only; do not mix other dialects."
        "lebanese", "lebanese arabic", "اللبنانية", "لبناني" -> "Use natural Lebanese Arabic only; do not mix other dialects."
        "palestinian", "palestinian arabic", "الفلسطينية", "فلسطيني" -> "Use natural Palestinian Arabic only; do not mix other dialects."
        "jordanian", "jordanian arabic", "الأردنية", "أردني" -> "Use natural Jordanian Arabic only; do not mix other dialects."
        "gulf", "gulf arabic", "الخليجية", "خليجي" -> "Use natural Gulf Arabic only; do not mix other dialects."
        "saudi", "saudi arabic", "السعودية", "سعودي" -> "Use natural Saudi Arabic only; do not mix other dialects."
        "najdi", "najdi arabic", "النجدية", "نجدي" -> "Use natural Najdi Arabic only; do not mix other dialects."
        "hijazi", "hijazi arabic", "الحجازية", "حجازي" -> "Use natural Hijazi Arabic only; do not mix other dialects."
        "kuwaiti", "kuwaiti arabic", "الكويتية", "كويتي" -> "Use natural Kuwaiti Arabic only; do not mix other dialects."
        "emirati", "emirati arabic", "الإماراتية", "إماراتي" -> "Use natural Emirati Arabic only; do not mix other dialects."
        "qatari", "qatari arabic", "القطرية", "قطري" -> "Use natural Qatari Arabic only; do not mix other dialects."
        "bahraini", "bahraini arabic", "البحرينية", "بحريني" -> "Use natural Bahraini Arabic only; do not mix other dialects."
        "omani", "omani arabic", "العمانية", "عماني" -> "Use natural Omani Arabic only; do not mix other dialects."
        "yemeni", "yemeni arabic", "اليمنية", "يمني" -> "Use natural Yemeni Arabic only; do not mix other dialects."
        "moroccan", "moroccan darija", "المغربية", "مغربي" -> "Use natural Moroccan Darija only; do not mix other dialects."
        "algerian", "algerian arabic", "الجزائرية", "جزائري" -> "Use natural Algerian Arabic only; do not mix other dialects."
        "tunisian", "tunisian arabic", "التونسية", "تونسي" -> "Use natural Tunisian Arabic only; do not mix other dialects."
        "libyan", "libyan arabic", "الليبية", "ليبي" -> "Use natural Libyan Arabic only; do not mix other dialects."
        "sudanese", "sudanese arabic", "السودانية", "سوداني" -> "Use natural Sudanese Arabic only; do not mix other dialects."
        "hassaniya", "hassaniya arabic", "الحسانية", "حسانية" -> "Use natural Hassaniya Arabic only; do not mix other dialects."
        else -> "Use clear, accurate Modern Standard Arabic (العربية الفصحى). Do not use colloquial dialects."
    }
}
