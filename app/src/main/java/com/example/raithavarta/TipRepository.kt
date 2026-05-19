package com.example.raithavarta

class TipRepository(private val dao: TipDao) {

    suspend fun insertDefaultTips() {

        if (dao.getTips("Rice").isEmpty()) {

            dao.insertTip(
                TipEntity(0,"Rice","🌾",
                    "Maintain proper water level.",
                    "ಸರಿಯಾದ ನೀರಿನ ಮಟ್ಟವನ್ನು ಕಾಯ್ದುಕೊಳ್ಳಿ")
            )

            dao.insertTip(
                TipEntity(0,"Rice","💧",
                    "Use certified quality seeds.",
                    "ಉತ್ತಮ ಗುಣಮಟ್ಟದ ಬೀಜ ಬಳಸಿ")
            )

            dao.insertTip(
                TipEntity(0,"Rice","🌱",
                    "Apply fertilizers at correct intervals.",
                    "ಸರಿಯಾದ ಸಮಯದಲ್ಲಿ ಗೊಬ್ಬರ ಹಾಕಿ")
            )
        }

        if (dao.getTips("Tomato").isEmpty()) {

            dao.insertTip(
                TipEntity(0,"Tomato","🍅",
                    "Water plants regularly.",
                    "ನಿಯಮಿತವಾಗಿ ನೀರು ಹಾಕಿ")
            )

            dao.insertTip(
                TipEntity(0,"Tomato","☀️",
                    "Ensure good sunlight exposure.",
                    "ಸಾಕಷ್ಟು ಸೂರ್ಯನ ಬೆಳಕು ನೀಡಿ")
            )

            dao.insertTip(
                TipEntity(0,"Tomato","🛡️",
                    "Monitor pest control frequently.",
                    "ಹುಳು ನಿಯಂತ್ರಣವನ್ನು ಗಮನಿಸಿ")
            )
        }

        if (dao.getTips("Coconut").isEmpty()) {

            dao.insertTip(
                TipEntity(0,"Coconut","🥥",
                    "Use organic manure.",
                    "ಸೇಂದ್ರೀಯ ಗೊಬ್ಬರ ಬಳಸಿ")
            )

            dao.insertTip(
                TipEntity(0,"Coconut","💦",
                    "Water regularly.",
                    "ನಿಯಮಿತವಾಗಿ ನೀರು ಹಾಕಿ")
            )

            dao.insertTip(
                TipEntity(0,"Coconut","🍃",
                    "Remove dry leaves often.",
                    "ಒಣ ಎಲೆಗಳನ್ನು ತೆಗೆದುಹಾಕಿ")
            )
        }

        if (dao.getTips("Areca").isEmpty()) {

            dao.insertTip(
                TipEntity(0,"Areca","🌴",
                    "Maintain irrigation.",
                    "ನಿಯಮಿತ ನೀರಾವರಿ ಮಾಡಿ")
            )

            dao.insertTip(
                TipEntity(0,"Areca","🌞",
                    "Protect from strong sunlight.",
                    "ನೆರಳಿನ ರಕ್ಷಣೆ ನೀಡಿ")
            )

            dao.insertTip(
                TipEntity(0,"Areca","🌿",
                    "Apply organic compost.",
                    "ಸೇಂದ್ರೀಯ ಕಂಪೋಸ್ಟ್ ಬಳಸಿ")
            )
        }
    }

    suspend fun getTips(crop: String) = dao.getTips(crop)
}