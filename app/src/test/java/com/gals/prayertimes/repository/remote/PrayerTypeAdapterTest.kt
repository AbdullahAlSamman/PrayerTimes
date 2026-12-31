package com.gals.prayertimes.repository.remote

import com.gals.prayertimes.repository.remote.model.PrayerNameResponse
import com.gals.prayertimes.repository.remote.model.PrayersResponse
import com.gals.prayertimes.repository.remote.model.SinglePrayer
import com.google.gson.GsonBuilder
import org.junit.Assert.assertEquals
import org.junit.Test

class PrayerTypeAdapterTest {

    private val gson = GsonBuilder()
        .registerTypeAdapter(PrayersResponse::class.java, PrayerTypeAdapter())
        .create()

    @Test
    fun `Given prayers out of order, when parsed, then both dates and all six times match their keys`() {
        val json = """
            {
                "sDate": "01.02.2023",
                "mDate": "10.07.1444",
                "prayers": {
                    "asr": "15:25",
                    "sunrise": "06:08",
                    "isha": "19:15",
                    "duhr": "12:18",
                    "fajer": "04:53",
                    "maghrib": "17:46"
                }
            }
        """.trimIndent()

        val response = gson.fromJson(json, PrayersResponse::class.java)

        assertEquals("01.02.2023", response.sDate)
        assertEquals("10.07.1444", response.mDate)
        val expected = setOf(
            SinglePrayer(PrayerNameResponse.FAJER, "04:53"),
            SinglePrayer(PrayerNameResponse.SUNRISE, "06:08"),
            SinglePrayer(PrayerNameResponse.DUHR, "12:18"),
            SinglePrayer(PrayerNameResponse.ASR, "15:25"),
            SinglePrayer(PrayerNameResponse.MAGHRIB, "17:46"),
            SinglePrayer(PrayerNameResponse.ISHA, "19:15")
        )
        assertEquals(expected.size, response.prayers.size)
        assertEquals(expected, response.prayers.toSet())
    }

    @Test
    fun `Given an unfamiliar prayer key, when parsed, then only that entry is unknown`() {
        val json = """{"prayers":{"extra":"05:10","sunrise":"06:08"}}"""

        val response = gson.fromJson(json, PrayersResponse::class.java)

        assertEquals(2, response.prayers.size)
        assertEquals(
            setOf(
                SinglePrayer(PrayerNameResponse.UNKNOWN, "05:10"),
                SinglePrayer(PrayerNameResponse.SUNRISE, "06:08")
            ),
            response.prayers.toSet()
        )
    }

    @Test
    fun `Given an empty object, when parsed, then the repository receives its no data response`() {
        val response = gson.fromJson("{}", PrayersResponse::class.java)

        assertEquals(PrayersResponse("", "", emptyList()), response)
    }
}
