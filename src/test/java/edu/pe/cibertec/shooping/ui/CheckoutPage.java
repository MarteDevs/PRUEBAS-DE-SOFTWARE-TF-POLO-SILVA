package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class CheckoutPage {

    public static final Target ADD_TO_CART_BUTTON_FIRST_PRODUCT = Target
            .the("boton para agregar primer producto al carrito")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[4]/android.view.View[1]/android.view.View[3]/android.widget.Button"));

    public static final Target CART_ICON = Target
            .the("icono del carrito de compras")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[6]/android.view.View/android.view.View[3]/android.view.View[2]"));

    public static final Target CART_LIST_CONTAINER = Target
            .the("contenedor de la lista del carrito")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[3]"));

    public static final Target CHECKOUT_BUTTON = Target
            .the("boton de proceder al pago")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[4]/android.widget.Button"));

    public static final Target SHIPPING_METHOD_RADIO = Target
            .the("radio button de metodo de envio")
            .located(AppiumBy.xpath(
                    "//android.widget.ScrollView/android.view.View[2]/android.view.View[3]/android.widget.RadioButton"));

    public static final Target SHIPPING_ADDRESS_FIELD = Target
            .the("campo de direccion de envio")
            .located(AppiumBy.xpath("(//android.widget.EditText)[1]"));

    public static final Target CITY_FIELD = Target
            .the("campo de ciudad")
            .located(AppiumBy.xpath("(//android.widget.EditText)[2]"));

    public static final Target ZIP_CODE_FIELD = Target
            .the("campo de codigo postal")
            .located(AppiumBy.xpath("(//android.widget.EditText)[3]"));

    public static final Target CONFIRM_PAYMENT_BUTTON = Target
            .the("boton para procesar el pago")
            .located(AppiumBy.xpath(
                    "//android.widget.ScrollView/android.view.View[4]/android.widget.Button"));

    public static final Target SUCCESS_MESSAGE = Target
            .the("mensaje de pedido confirmado")
            .located(AppiumBy.xpath(
                    "//android.widget.TextView[@text='¡Pedido Confirmado!']"));

    public static final Target EMPTY_CART_MESSAGE = Target
            .the("mensaje de carrito vacio")
            .located(AppiumBy.xpath(
                    "//android.widget.TextView[@text='Tu carrito está vacío']"));

    public static final Target ERROR_ADDRESS_MESSAGE = Target
            .the("mensaje de error de direccion requerida")
            .located(AppiumBy.xpath(
                    "//android.widget.TextView[@text='La dirección es requerida']"));
}
