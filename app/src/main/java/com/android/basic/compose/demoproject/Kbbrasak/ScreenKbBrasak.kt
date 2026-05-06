package com.android.basic.compose.demoproject.Kbbrasak

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.android.basic.compose.demoproject.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenBKBrasak() {

    // Navigation bar
    data class NavigationBarModel(
        val id : Int,
        val label: String,
        @DrawableRes val icon: Int
    )
    val navigationBarList  by remember { mutableStateOf<List<NavigationBarModel>>(
        listOf(
            NavigationBarModel(
                id = 1,
                label = "Home",
                icon = R.drawable.ic_home
            ),
            NavigationBarModel(
                id = 2,
                label = "Template",
                icon = R.drawable.template
            ),
            NavigationBarModel(
                id = 3,
                label = "Locator",
                icon = R.drawable.ic_locator
            ),
            NavigationBarModel(
                id = 4,
                label = "Contact",
                icon = R.drawable.ic_call
            ),
        )
    ) }

   // Dialog Notifications
    var notificationDialog by remember { mutableStateOf(false) }
    var singleSelected1 by remember { mutableIntStateOf(0) }
    val option = arrayOf("Transaction", "Announcements")

    if (notificationDialog) {
        Dialog(
            onDismissRequest = { notificationDialog = false },
            properties = DialogProperties(
                usePlatformDefaultWidth = false
            )
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text(text = "Notifications")
                        },
                        navigationIcon = {
                            FilledIconButton(
                                onClick = { notificationDialog = false}
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.ic_arrowback),null
                                )
                            }
                        }
                    )
                }
            ) { padding ->

                    Row(
                        modifier = Modifier
                            .padding(padding)
                            .fillMaxWidth()
                            .background(
                                colorResource(R.color.concrete).copy(.5f),
                                shape = CircleShape
                            )
                    ) {
                        SingleChoiceSegmentedButtonRow(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 4.dp)
                        ) {
                            option.forEachIndexed { index, label ->
                                SegmentedButton(
                                    onClick = {
                                        singleSelected1 = index
                                    },
                                    selected = if (singleSelected1 == index) true else false,
                                    shape = RoundedCornerShape(50),
                                    colors = SegmentedButtonDefaults.colors(
                                        activeContainerColor = colorResource(R.color.clouds),
                                        activeContentColor = colorResource(R.color.black),
                                        inactiveContainerColor = Color.Transparent,
                                        inactiveContentColor = colorResource(R.color.black),
                                        inactiveBorderColor = Color.Transparent,
                                        disabledActiveContainerColor = colorResource(R.color.purple_500),
                                        disabledActiveContentColor = colorResource(R.color.purple_500),
                                        disabledActiveBorderColor = colorResource(R.color.purple_500),
                                        disabledInactiveContainerColor = colorResource(R.color.purple_500),
                                        disabledInactiveContentColor = colorResource(R.color.purple_500),
                                        disabledInactiveBorderColor = colorResource(R.color.purple_500),
                                    )

                                ) {
                                    Text(
                                        text = label
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        // Dialog Qr Code
        var qrCode by remember { mutableStateOf(false) }
        if (qrCode) {
            Dialog(
                onDismissRequest = { qrCode = false },
                properties = DialogProperties(
                    usePlatformDefaultWidth = false
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(colorResource(R.color.light_blue).copy(0.9f))
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Close Button (Top Right)
                        IconButton(
                            onClick = { qrCode = false },
                            modifier = Modifier
                                .padding(16.dp),
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = colorResource(R.color.purple_500),
                                contentColor = MaterialTheme.colorScheme.background
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close"
                               )
                        }
                    }
                    //  Content Center
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(top = 60.dp)
                        ) {

                            accountList.forEachIndexed { index, account ->
                                Card(
                                    modifier = Modifier
                                        .padding(4.dp)
                                        .weight(1f)
                                        .height(64.dp)
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .padding(8.dp)
                                    ) {
                                        Text(text = "${account.accountType} Account")
                                        Spacer(Modifier.weight(1f))
                                        Text(
                                            text = account.amount,
                                            fontSize = 18.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .padding(top = 160.dp)
                            .fillMaxSize()
                            .background(
                                colorResource(R.color.light_blue_grey),
                                shape = RoundedCornerShape(topEnd = 12.dp, topStart = 12.dp)
                            )
                    ) {
                        Image(
                            painter = painterResource(R.drawable.qr), null,
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth()
                                .height(450.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.None
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 64.dp, vertical = 16.dp)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                IconButton(
                                    onClick = {},
                                    modifier = Modifier
                                        .background(
                                            colorResource(R.color.purple_500),
                                            shape = CircleShape
                                        )

                                ) {
                                    Image(
                                        painter = painterResource(R.drawable.ic_upload), null,
                                        colorFilter = ColorFilter.tint(color = MaterialTheme.colorScheme.background)
                                    )
                                }
                                Text(text = "Download")
                            }
           Spacer(Modifier.weight(1f))
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                IconButton(
                                    onClick = {},
                                    modifier = Modifier
                                        .background(
                                            color = colorResource(R.color.purple_500),
                                            shape = CircleShape
                                        ),
                                    colors = IconButtonDefaults.iconButtonColors(
                                        contentColor = MaterialTheme.colorScheme.background
                                    )
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Share, null,
                                        modifier = Modifier
                                            .background(color = colorResource(R.color.purple_500)),
                                        tint = MaterialTheme.colorScheme.background
                                    )
                                }
                                Text(text = "Share")
                            }
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Button(
                                onClick = {},
                                modifier = Modifier
                                    .padding(horizontal = 16.dp)
                                    .fillMaxWidth()
                                    .height(64.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colorResource(R.color.carrot),
                                    contentColor = Color.Black
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Create, null
                                )
                                Text(
                                    text = "Enter Amount", fontSize = 18.sp,
                                    modifier = Modifier
                                        .padding(start = 16.dp)
                                )
                            }

                        }

                    }
                }
            }
        }
        // Grid account type
        data class AccountTypeModel(
            val id: Int,
            val label: String,
            @DrawableRes val icons: Int
        )

        var accountTypeList by remember {
            mutableStateOf<List<AccountTypeModel>>(
                listOf(
                    AccountTypeModel(
                        id = 1,
                        label = "Account",
                        icons = R.drawable.account
                    ),
                    AccountTypeModel(
                        id = 2,
                        label = "Cards",
                        icons = R.drawable.credit_cards
                    ),
                    AccountTypeModel(
                        id = 3,
                        label = "Deposits",
                        icons = R.drawable.ic_deposit
                    ),
                    AccountTypeModel(
                        id = 4,
                        label = "Loans",
                        icons = R.drawable.loan
                    ),
                    AccountTypeModel(
                        id = 5,
                        label = "Cash-Code",
                        icons = R.drawable.lock
                    ),
                    AccountTypeModel(
                        id = 6,
                        label = "Top-Up",
                        icons = R.drawable.ic_transfer
                    ),

                    )
            )
        }


        // Drawer Block
        data class DrawerItemModel(
            val id: Int,
            val label: String,
            @DrawableRes val icon: Int
        )

        var drawerList by remember {
            mutableStateOf<List<DrawerItemModel>>(
                listOf(
                    DrawerItemModel(
                        id = 1,
                        label = "Language",
                        icon = R.drawable.ic_language
                    ),
                    DrawerItemModel(
                        id = 2,
                        label = "Exchange Rate",
                        icon = R.drawable.exchange
                    ),
                    DrawerItemModel(
                        id = 3,
                        label = "Term & Condition",
                        icon = R.drawable.ic_term
                    ),
                    DrawerItemModel(
                        id = 4,
                        label = "Security & Tips",
                        icon = R.drawable.lock
                    ),
                    DrawerItemModel(
                        id = 5,
                        label = "Invite Friend",
                        icon = R.drawable.share
                    ),
                    DrawerItemModel(
                        id = 6,
                        label = "Feedback",
                        icon = R.drawable.ic_feedback
                    ),
                    DrawerItemModel(
                        id = 7,
                        label = "FAQs",
                        icon = R.drawable.ic_faqs
                    ),
                    DrawerItemModel(
                        id = 8,
                        label = "Setting",
                        icon = R.drawable.ic_settings
                    ),
                    DrawerItemModel(
                        id = 9,
                        label = "Log Out",
                        icon = R.drawable.ic_signout
                    ),

                    )
            )
        }
        var drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
        val scope = rememberCoroutineScope()
        var selectedIndexs by remember { mutableIntStateOf(0) }
        var selectedBar by remember { mutableIntStateOf(0) }

        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet(
                    drawerContainerColor = colorResource(R.color.wet_asphalt),
                    drawerContentColor = MaterialTheme.colorScheme.background,
                    modifier = Modifier
                        .clip(shape = RoundedCornerShape(1.dp))
                ) {
                    Column() {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(100.dp),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.ic_contact), null,
                                    modifier = Modifier
                                        .size(64.dp)
                                        .padding(start = 16.dp),
                                    colorFilter = ColorFilter.tint(colorResource(R.color.carrot))
                                )
                                Column(
                                    modifier = Modifier
                                        .padding(start = 16.dp)
                                ) {
                                    Text(
                                        text = "Seng Serng",
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(text = "View Profile")
                                }
                            }
                        }
                        HorizontalDivider()

                    }
                    drawerList.forEachIndexed { index, drawer ->
                        NavigationDrawerItem(
                            selected = index == selectedIndexs,
                            onClick = {
                                selectedIndexs = index
                                scope.launch {
                                    drawerState.close()
                                }
                            },
                            label = {
                                Text(text = drawer.label, color = Color.White, fontSize = 18.sp)
                            },
                            icon = {
                                Image(
                                    painter = painterResource(drawer.icon), null,
                                    colorFilter = ColorFilter.tint(colorResource(R.color.carrot))
                                )
                            },
                            shape = RoundedCornerShape(8.dp),
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = colorResource(R.color.carrot).copy(0.2f)
                            )
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "Version 4.3.4 (6)")
                        Text(text = "Latest Version of KB PRASAK Mobile")
                    }


                }
            }
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = colorResource(R.color.purple_500),
                            titleContentColor = Color.White
                        ),
                        title = {
                            Row() {
                                Image(
                                    painter = painterResource(R.drawable.ic_brasak),
                                    contentDescription = null,
                                )
                            }
                        },
                        navigationIcon = {
                            IconButton(
                                onClick = {
                                    scope.launch {
                                        if (drawerState.isClosed) {
                                            drawerState.open()
                                        } else {
                                            drawerState.close()
                                        }
                                    }
                                }
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.ic_menu),
                                    contentDescription = null,
                                )
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = {
                                    notificationDialog = true
                                }
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.ic_notification),
                                    contentDescription = null,
                                    modifier = Modifier
                                        .size(30.dp)
                                        .background(
                                            Color.White.copy(alpha = 0.2f),
                                            shape = CircleShape
                                        ),
                                    colorFilter = ColorFilter.tint(colorResource(R.color.clouds))
                                )
                            }
                            IconButton(
                                onClick = {
                                    qrCode = true
                                }
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.qr_code),
                                    contentDescription = null

                                )
                            }
                        }
                    )
                },

                bottomBar = {
                    NavigationBar(
                        modifier = Modifier
                            .border(1.dp, color = colorResource(R.color.carrot)),
                        tonalElevation = 12.dp
                    ) {
                        navigationBarList.forEachIndexed { index, bottomBar ->
                            NavigationBarItem(
                                selected = index == selectedBar,
                                onClick = {
                                    selectedBar = index
                                },
                                label = { Text(text = bottomBar.label) },
                                icon = {
                                    Image(
                                        painter = painterResource(bottomBar.icon), null,
                                        modifier = Modifier
                                            .sizeIn(32.dp),
                                        contentScale = ContentScale.Crop
                                    )
                                }
                            )
                        }

                    }
                },
                floatingActionButton = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset(y = 60.dp, x = 20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        IconButton(
                            onClick = {},
                            modifier = Modifier
                                .background(
                                    colorResource(R.color.carrot),
                                    shape = CircleShape
                                )
                                .size(64.dp)

                        ) {
                            Image(
                                painter = painterResource(R.drawable.ic_scanner),
                                contentDescription = null,
                                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.background)
                            )
                        }
                    }
                }

            ) { innerPadding ->
                val pagerState = rememberPagerState(
                    initialPage = 0,
                    pageCount = { 2 }
                )
                LazyColumn(
                    modifier = Modifier
                        .padding(innerPadding)
                ) {
                    item {
                        HorizontalPager(
                            state = pagerState,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        ) { page ->
                            Box(
                                modifier = Modifier
                                    .padding(6.dp)
                                    .border(
                                        1.dp, color = Color.Gray,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clip(RoundedCornerShape(12.dp))
                                    .fillMaxWidth()
                                    .height(180.dp)
                                    .background(colorResource(R.color.clouds))
                            ) {
                                Column() {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(60.dp)
                                            .background(colorResource(R.color.carrot)),
                                        contentAlignment = Alignment.CenterStart
                                    ) {
                                        Text(
                                            text = "SENG SERNG",
                                            fontFamily = FontFamily.SansSerif,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            modifier = Modifier.padding(start = 10.dp),
                                            fontSize = 18.sp
                                        )
                                    }
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(60.dp)
                                            .background(colorResource(R.color.clouds)),
                                        contentAlignment = Alignment.CenterStart
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .padding(10.dp)
                                        ) {
                                            Column() {
                                                Text(
                                                    text = "Digital Account | 000 111 222 333",
                                                    fontSize = 16.sp,
                                                )
                                                Spacer(Modifier.height(4.dp))

                                                Text(
                                                    text = "2.00 ${accountList[page].accountType}",
                                                    fontSize = 16.sp,
                                                )
                                            }

                                            Spacer(Modifier.weight(1f))

                                            Image(
                                                painter = painterResource(R.drawable.ic_show),
                                                contentDescription = null,
                                                modifier = Modifier
                                                    .size(45.dp)
                                            )
                                        }
                                    }
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(60.dp)
                                            .background(colorResource(R.color.clouds)),
                                        contentAlignment = Alignment.CenterStart
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .border(1.dp, Color.Gray),
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .border(1.dp, Color.Gray)
                                                    .weight(1f),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                Row(
                                                    modifier = Modifier
                                                        .padding(10.dp),
                                                    verticalAlignment = Alignment.CenterVertically

                                                ) {
                                                    Image(
                                                        painter = painterResource(R.drawable.ic_transfer),
                                                        contentDescription = null,
                                                        modifier = Modifier
                                                            .size(32.dp),
                                                        colorFilter = ColorFilter.tint(colorResource(R.color.carrot))
                                                    )

                                                    Spacer(Modifier.width(10.dp))

                                                    Text(
                                                        text = "Transfers",
                                                        fontSize = 18.sp
                                                    )
                                                }

                                                VerticalDivider()

                                                Row(
                                                    modifier = Modifier
                                                        .padding(10.dp),
                                                    verticalAlignment = Alignment.CenterVertically

                                                ) {
                                                    Image(
                                                        painter = painterResource(R.drawable.ic_credit),
                                                        contentDescription = null,
                                                        modifier = Modifier
                                                            .size(32.dp),
                                                        colorFilter = ColorFilter.tint(colorResource(R.color.carrot))
                                                    )

                                                    Spacer(Modifier.width(10.dp))

                                                    Text(
                                                        text = "Payments",
                                                        fontSize = 18.sp
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
    // Grid block
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 8.dp)
                        ) {
                            LazyVerticalGrid(
                                columns = GridCells.Fixed(3),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(310.dp)
                            ) {

                                items(accountTypeList.size) { index ->
                                    Box(
                                        modifier = Modifier
                                            .size(150.dp)
                                            .border(1.dp, Color.Black.copy(.1f)),
                                        contentAlignment = Alignment.Center

                                    ) {
                                        Column(
                                            verticalArrangement = Arrangement.Center,
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Image(
                                                painter = painterResource(accountTypeList[index].icons),
                                                null,
                                                modifier = Modifier
                                                    .size(50.dp),
                                                colorFilter = ColorFilter.tint(colorResource(R.color.carrot))
                                            )
                                            Spacer(Modifier.height(8.dp))
                                            Text(
                                                fontFamily = FontFamily.SansSerif,
                                                fontWeight = FontWeight.Medium,
                                                fontSize = 18.sp,
                                                text = accountTypeList[index].label
                                            )
                                        }

                                    }
                                }
                            }
                        }

                        val pagerState1 = rememberPagerState(pageCount = { promotionList.size })
// slice auto coding
                        LaunchedEffect(Unit) {
                            while (true) {
                                delay(3000)
                                val nextPage = (pagerState1.currentPage + 1) % pagerState1.pageCount
                                pagerState1.animateScrollToPage(nextPage)
                            }
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                        ) {
                            HorizontalPager(
                                state = pagerState1
                            ) { page ->
                                Box(
                                    modifier = Modifier
                                        .padding(horizontal = 8.dp)
                                        .fillMaxWidth()
                                        .height(150.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color.Red)
                                ) {
                                    Image(
                                        painter = painterResource(promotionList[page].promote_img), null,
                                        contentScale = ContentScale.Crop
                                    )

                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .wrapContentHeight()
                                            .align(Alignment.BottomCenter)
                                            .padding(8.dp),
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        repeat(pagerState1.pageCount) { interaction ->
                                            val color = if (pagerState1.currentPage == interaction) colorResource(R.color.carrot)
                                            else Color.LightGray
                                            Box(
                                                modifier = Modifier
                                                    .padding(4.dp)
                                                    .clip(CircleShape)
                                                    .background(color)
                                                    .size(8.dp )
                                            ) { }

                                        }

                                    }

                                }

                            }

                        }
                    }
                }
            }
        }
    }

@Composable
@Preview
fun ScreenBKBrasakPreview() {
    ScreenBKBrasak()
//    ScreenTemplate()
//    ScreenQRCode1()

}


