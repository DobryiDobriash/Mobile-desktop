
    class Book (val title: String, val author: String, val pages: Int, var isRead: Boolean){

        fun markAsRead(){
            isRead = true
        }

        fun info():String {
            return "$title - $author, $pages стр., ${if (isRead){"Прочитан"} else {"Не прочитанно"}}"
        }
    }
    fun main(){
        val b = Book ("Мастер и Маргарита", "Булгаков", 480, false,);
        println(b.info())
        b.markAsRead()
        println(b.info())
    }
