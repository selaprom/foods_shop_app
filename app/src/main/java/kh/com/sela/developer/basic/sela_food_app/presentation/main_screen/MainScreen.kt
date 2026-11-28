package kh.com.sela.developer.basic.sela_food_app.presentation.main_screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import kh.com.sela.developer.basic.sela_food_app.R
import kh.com.sela.developer.basic.sela_food_app.Util.rememberBottomBarVisibility
import kh.com.sela.developer.basic.sela_food_app.data.base.BaseUiState
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.AuthUser
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.CartResponse
import kh.com.sela.developer.basic.sela_food_app.domain.model.response.ProductDto
import kh.com.sela.developer.basic.sela_food_app.presentation.cart_screen.ScreenCart
import kh.com.sela.developer.basic.sela_food_app.presentation.components.BottomNavigationBar
import kh.com.sela.developer.basic.sela_food_app.presentation.favorit_screen.ScreenFavorite
import kh.com.sela.developer.basic.sela_food_app.presentation.home_screen.ScreenHome
import kh.com.sela.developer.basic.sela_food_app.presentation.order_screen.ScreenOrder
import kh.com.sela.developer.basic.sela_food_app.presentation.profile_screen.ScreenProfile
import kh.com.sela.developer.basic.sela_food_app.ui.theme.OldGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onClicktoCart: () -> Unit,
    onSearchClick: () -> Unit,
    onProductClick: (ProductDto) -> Unit,
    onLogout: () -> Unit,
    mainVM: MainVM = viewModel(),
    user: AuthUser

) {
    var itemselected by rememberSaveable { mutableStateOf<String>("Home") }

    val listState = rememberLazyGridState()

    val bottomBarVisible by rememberBottomBarVisibility(
        listState = listState
    )

    val badgeState by mainVM.uiState.collectAsStateWithLifecycle()


    var badgeCount by remember { mutableStateOf(0) }

    LaunchedEffect(Unit){
        mainVM.getCart()
    }


    when(badgeState){
        is BaseUiState.Success -> {
            badgeCount = (badgeState as BaseUiState.Success<CartResponse>).data.data.size
        }
        else -> {}
    }


    val gradient = Brush.verticalGradient(
        colors = listOf(OldGreen, OldGreen.copy(alpha = 0.6f))
    )

    Scaffold(
        modifier = Modifier
            .background(gradient)
            .fillMaxSize()
            .imePadding(),
        topBar = {
            TopAppBar(
                modifier = Modifier.background(gradient),

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    scrolledContainerColor = Color.Transparent,
                    actionIconContentColor = Color.White,
                    titleContentColor = Color.White
                ),
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier,
                            shape = CircleShape,
                            color = Color.White,


                        ) {
                            AsyncImage(
                                model = user.imageUrl,

                                contentDescription ="profile",
                                modifier = Modifier.size(50.dp).clip(shape = CircleShape),

                                alignment = Alignment.Center,
                                contentScale = ContentScale.Crop,
                                placeholder = painterResource(R.drawable.ic_person),
                                error = painterResource(R.drawable.ic_person),
                                fallback = painterResource(R.drawable.ic_person)

                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(
                            verticalArrangement = Arrangement.spacedBy(-5.dp)
                        ) {
                            Text("hello", fontSize = 17.sp)
                            Text(
                                text = user.name,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 17.sp
                            )

                        }
                    }
                },
                actions = {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications"
                        )
                    }

                    IconButton(
                        onClick = {
                            onClicktoCart()
                        }
                    ) {
                        BadgedBox(
                            badge = {
                                if (badgeCount > 0){
                                    Badge(
                                        containerColor = Color.Red,
                                    ){
                                        Text(text = badgeCount.toString())
                                    }
                                }

                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Notifications"
                            )
                        }

                    }


                }
            )
        },
        bottomBar = {

            AnimatedVisibility(
                visible = bottomBarVisible,
                enter = slideInVertically {
                    it
                } + fadeIn(),
                exit = slideOutVertically {
                    it
                } + fadeOut()
            ) {
                BottomNavigationBar(
                    onselectedRoute = itemselected,
                    onItemClick = { item ->
                        itemselected = item
                    }
                )
            }

        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)


        ) {
            when (itemselected) {
                "Home" -> ScreenHome(
                    onProductClick = { product ->
                        onProductClick(product)
                    },
                    listState = listState

                )

                "Favorite" -> ScreenFavorite()
                "Order" -> ScreenOrder()

                "Account" -> ScreenProfile(
                    onLogout = onLogout
                )
            }

        }
    }
}


@Composable
fun SearchBarButton(
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = Color.Gray
            )

            Spacer(Modifier.width(8.dp))

            Text(
                text = "Search products...",
                color = Color.Gray
            )
        }
    }
}