package com.example.lab4city.data

import com.example.lab4city.R

object DataProvider {
    private val recommendations = listOf(
        // Кофейни
        Recommendation(1, "Кофейня 'Роль'", "Идеальный баланс, гармония вкуса. Одна из лучших кофеен города по версии журналистов.", R.drawable.ic_coffee, "coffee"),
        Recommendation(2, "Coffee Like", "Мощный, ярко выраженный кофеиновый удар для тех, кто любит крепкий кофе.", R.drawable.ic_coffee, "coffee"),
        Recommendation(3, "Хаски Кофе", "Нежно-молочная версия латте, мягко и деликатно. Отличный выбор для любителей кофе без горечи.", R.drawable.ic_coffee, "coffee"),
        Recommendation(4, "One Price Coffee", "Вкусный и красивый кофе с приятной подачей и авторским дизайном.", R.drawable.ic_coffee, "coffee"),
        Recommendation(5, "Кофе 'Семь'", "Уютная атмосфера и уникальный «Чай ижевского купца» с самоидентификацией.", R.drawable.ic_coffee, "coffee"),

        // Рестораны
        Recommendation(6, "Ресторан 'Бобровая долина'", "Традиционная удмуртская кухня в самом сердце города.", R.drawable.ic_bobr_dol, "restaurant"),
        Recommendation(7, "Ресторан Карэ", "Современный городской ресторан с акцентом на кавказскую и восточную кухню.", R.drawable.ic_restaurant, "restaurant"),
        Recommendation(8, "Ваще огонь", "Мясной ресторан с рок-н-роллом. По выходным — живые рок-концерты.", R.drawable.ic_restaurant, "restaurant"),
        Recommendation(9, "Косой переулок", "Кафе для маглов и волшебников с блюдами из вселенной Гарри Поттера.", R.drawable.ic_restaurant, "restaurant"),
        Recommendation(10, "Провинциалы", "Гастробар с дерзким характером и необычными сочетаниями (паста с тамбовским окороком и др.).", R.drawable.ic_restaurant, "restaurant"),

        // Парки
        Recommendation(11, "Парк Горького", "Самый старый парк с аттракционами, колесом обозрения и выходом к набережной.", R.drawable.ic_gorky, "park"),
        Recommendation(12, "Парк Кирова", "Самая большая лесопарковая зона с прудом, картингом, веревочным парком и местами для пикников.", R.drawable.ic_park, "park"),
        Recommendation(13, "Березовая роща", "Одно из самых зеленых мест города, также известное как «Козий парк» со скульптурой козы.", R.drawable.ic_park, "park"),
        Recommendation(14, "Парк Космонавтов", "Популярное место для прогулок и активного отдыха среди жителей жилого района.", R.drawable.ic_park, "park"),
        Recommendation(15, "Ижевский зоопарк", "Один из лучших зоопарков России, где можно увидеть белых медведей и амурских тигров.", R.drawable.ic_park, "park"),

        //Детские места
        Recommendation(16, "КидБург", "Город профессий, где дети могут попробовать себя в разных специальностях.", R.drawable.ic_children, "children"),
        Recommendation(17, "Детский городок 'Планета ХА ХА'", "Игровые площадки и развлечения для самых маленьких.", R.drawable.ic_children, "children"),
        Recommendation(18, "Сигма Парк", "Один из крупнейших игровых центров города с тематическими комнатами и аниматорами.", R.drawable.ic_children, "children"),
        Recommendation(19, "ХаХа Парк", "Игровой центр с лабиринтами, сухими бассейнами и горками для детей от 2 до 10 лет.", R.drawable.ic_children, "children"),
        Recommendation(20, "CrazyDrift", "Электро дрифт-картинг для детей и подростков на безопасной трассе.", R.drawable.ic_children, "children"),

        // Торговые центры
        Recommendation(21, "ТРК 'Петровский'", "Магазины, кинотеатр, фудкорт и детская игровая комната.", R.drawable.ic_mall, "mall"),
        Recommendation(22, "ТЦ 'Талисман'", "Огромный выбор товаров для всей семьи, рестораны и кафе, а также кинотеатр.", R.drawable.ic_mall, "mall"),
        Recommendation(23, "ТРК 'Столица'", "Современный торгово-развлекательный центр с популярными магазинами.", R.drawable.ic_mall, "mall"),
        Recommendation(24, "ТРЦ 'Матрица'", "Один из самых популярных ТЦ в Устиновском районе с большим выбором товаров и услуг.", R.drawable.ic_mall, "mall"),
        Recommendation(25, "ТРЦ 'Сигма'", "Крупный торговый центр, где можно найти не только магазины, но и отличные варианты для шопинга.", R.drawable.ic_mall, "mall"),
    )

    fun getRecommendationsByCategory(categoryId: String): List<Recommendation> =
        recommendations.filter { it.categoryId == categoryId }

    fun getRecommendationById(id: Int): Recommendation? =
        recommendations.find { it.id == id }
}