package com.android.basic.compose.demoproject.Kbbrasak

import androidx.annotation.DrawableRes
import com.android.basic.compose.demoproject.R

data class AccountModel(
        val id: Int ,
        val accountType: AccountType,
        val amount: String
    )

    enum class AccountType{
        KHR,
        USD
    }

    val accountList = listOf<AccountModel>(
        AccountModel(
            id = 1,
            accountType = AccountType.KHR,
            amount = "000 111 222 333"
        ),
        AccountModel(
            id = 2,
            accountType = AccountType.USD,
            amount = "000 111 222 444"
        ),
    )

data class PromotionModel(
    val id: String,
    val title: String,
    val subtitle: String,
    @DrawableRes val promote_img : Int
)

val promotionList = listOf(
    PromotionModel("1","Special Discount","Get 20% off today", R.drawable.promotion_1),
    PromotionModel("2","Weekend Offer","Buy 1 Get 1 Free",R.drawable.promotion_4),
    PromotionModel("3","Holiday Deal","Save up to 50%",R.drawable.promotion_5),
    PromotionModel("4","Limited Time","Free delivery today",R.drawable.promotion_4),

    PromotionModel("5","Mega Sale","Big discounts available",R.drawable.promotion_5),
    PromotionModel("6","Flash Deal","Only for today",R.drawable.promotion_4),
    PromotionModel("7","Hot Promotion","Special price for members",R.drawable.promotion_1),
    PromotionModel("8","Daily Offer","New deals every day",R.drawable.promotion_5),
    PromotionModel("9","Super Saver","Save more this week",R.drawable.promotion_4),
    PromotionModel("10","Exclusive Deal","Members get extra benefits",R.drawable.promotion_1),
    PromotionModel("11","Lucky Sale","Limited stock available",R.drawable.promotion_5),
    PromotionModel("12","Special Combo","Bundle and save",R.drawable.promotion_1),
    PromotionModel("13","New Arrival Promo","Discount on new items",R.drawable.promotion_4),
    PromotionModel("14","End of Season","Clearance sale",R.drawable.promotion_1)
)