import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Accounts from  '@/pages/Accounts.vue';
import AccountDetail from  '@/pages/AccountDetail.vue';
import Users from  '@/pages/Users.vue';
import UserDetail from  '@/pages/UserDetail.vue';
import PaymentMethods from  '@/pages/PaymentMethods.vue';
import PaymentMethodDetail from  '@/pages/PaymentMethodDetail.vue';
import Transactions from  '@/pages/Transactions.vue';
import TransactionDetail from  '@/pages/TransactionDetail.vue';
import Invoices from  '@/pages/Invoices.vue';
import InvoiceDetail from  '@/pages/InvoiceDetail.vue';
import Subscriptions from  '@/pages/Subscriptions.vue';
import SubscriptionDetail from  '@/pages/SubscriptionDetail.vue';
import InvoiceItems from  '@/pages/InvoiceItems.vue';
import InvoiceItemDetail from  '@/pages/InvoiceItemDetail.vue';
import Products from  '@/pages/Products.vue';
import ProductDetail from  '@/pages/ProductDetail.vue';
import Orders from  '@/pages/Orders.vue';
import OrderDetail from  '@/pages/OrderDetail.vue';
import OrderItems from  '@/pages/OrderItems.vue';
import OrderItemDetail from  '@/pages/OrderItemDetail.vue';
import Balances from  '@/pages/Balances.vue';
import BalanceDetail from  '@/pages/BalanceDetail.vue';
import Payouts from  '@/pages/Payouts.vue';
import PayoutDetail from  '@/pages/PayoutDetail.vue';
import Refunds from  '@/pages/Refunds.vue';
import RefundDetail from  '@/pages/RefundDetail.vue';
import Disputes from  '@/pages/Disputes.vue';
import DisputeDetail from  '@/pages/DisputeDetail.vue';
import Fees from  '@/pages/Fees.vue';
import FeeDetail from  '@/pages/FeeDetail.vue';
import TaxRates from  '@/pages/TaxRates.vue';
import TaxRateDetail from  '@/pages/TaxRateDetail.vue';
import Coupons from  '@/pages/Coupons.vue';
import CouponDetail from  '@/pages/CouponDetail.vue';
import Promotions from  '@/pages/Promotions.vue';
import PromotionDetail from  '@/pages/PromotionDetail.vue';
import Notifications from  '@/pages/Notifications.vue';
import NotificationDetail from  '@/pages/NotificationDetail.vue';
import Logs from  '@/pages/Logs.vue';
import LogDetail from  '@/pages/LogDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/accounts',
																				  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/accounts',
		name: 'Accounts',
		layout: DefaultLayout,
		component: Accounts,
	},
	{
	    path: '/account/:accountId', 
	    name: 'AccountDetail',
		layout: DefaultLayout,
	    component: AccountDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/users',
		name: 'Users',
		layout: DefaultLayout,
		component: Users,
	},
	{
	    path: '/user/:userId', 
	    name: 'UserDetail',
		layout: DefaultLayout,
	    component: UserDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/paymentMethods',
		name: 'PaymentMethods',
		layout: DefaultLayout,
		component: PaymentMethods,
	},
	{
	    path: '/paymentMethod/:paymentMethodId', 
	    name: 'PaymentMethodDetail',
		layout: DefaultLayout,
	    component: PaymentMethodDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/transactions',
		name: 'Transactions',
		layout: DefaultLayout,
		component: Transactions,
	},
	{
	    path: '/transaction/:transactionId', 
	    name: 'TransactionDetail',
		layout: DefaultLayout,
	    component: TransactionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/invoices',
		name: 'Invoices',
		layout: DefaultLayout,
		component: Invoices,
	},
	{
	    path: '/invoice/:invoiceId', 
	    name: 'InvoiceDetail',
		layout: DefaultLayout,
	    component: InvoiceDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/subscriptions',
		name: 'Subscriptions',
		layout: DefaultLayout,
		component: Subscriptions,
	},
	{
	    path: '/subscription/:subscriptionId', 
	    name: 'SubscriptionDetail',
		layout: DefaultLayout,
	    component: SubscriptionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/invoiceItems',
		name: 'InvoiceItems',
		layout: DefaultLayout,
		component: InvoiceItems,
	},
	{
	    path: '/invoiceItem/:invoiceItemId', 
	    name: 'InvoiceItemDetail',
		layout: DefaultLayout,
	    component: InvoiceItemDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/products',
		name: 'Products',
		layout: DefaultLayout,
		component: Products,
	},
	{
	    path: '/product/:productId', 
	    name: 'ProductDetail',
		layout: DefaultLayout,
	    component: ProductDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/orders',
		name: 'Orders',
		layout: DefaultLayout,
		component: Orders,
	},
	{
	    path: '/order/:orderId', 
	    name: 'OrderDetail',
		layout: DefaultLayout,
	    component: OrderDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/orderItems',
		name: 'OrderItems',
		layout: DefaultLayout,
		component: OrderItems,
	},
	{
	    path: '/orderItem/:orderItemId', 
	    name: 'OrderItemDetail',
		layout: DefaultLayout,
	    component: OrderItemDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/balances',
		name: 'Balances',
		layout: DefaultLayout,
		component: Balances,
	},
	{
	    path: '/balance/:balanceId', 
	    name: 'BalanceDetail',
		layout: DefaultLayout,
	    component: BalanceDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/payouts',
		name: 'Payouts',
		layout: DefaultLayout,
		component: Payouts,
	},
	{
	    path: '/payout/:payoutId', 
	    name: 'PayoutDetail',
		layout: DefaultLayout,
	    component: PayoutDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/refunds',
		name: 'Refunds',
		layout: DefaultLayout,
		component: Refunds,
	},
	{
	    path: '/refund/:refundId', 
	    name: 'RefundDetail',
		layout: DefaultLayout,
	    component: RefundDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/disputes',
		name: 'Disputes',
		layout: DefaultLayout,
		component: Disputes,
	},
	{
	    path: '/dispute/:disputeId', 
	    name: 'DisputeDetail',
		layout: DefaultLayout,
	    component: DisputeDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/fees',
		name: 'Fees',
		layout: DefaultLayout,
		component: Fees,
	},
	{
	    path: '/fee/:feeId', 
	    name: 'FeeDetail',
		layout: DefaultLayout,
	    component: FeeDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/taxRates',
		name: 'TaxRates',
		layout: DefaultLayout,
		component: TaxRates,
	},
	{
	    path: '/taxRate/:taxRateId', 
	    name: 'TaxRateDetail',
		layout: DefaultLayout,
	    component: TaxRateDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/coupons',
		name: 'Coupons',
		layout: DefaultLayout,
		component: Coupons,
	},
	{
	    path: '/coupon/:couponId', 
	    name: 'CouponDetail',
		layout: DefaultLayout,
	    component: CouponDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/promotions',
		name: 'Promotions',
		layout: DefaultLayout,
		component: Promotions,
	},
	{
	    path: '/promotion/:promotionId', 
	    name: 'PromotionDetail',
		layout: DefaultLayout,
	    component: PromotionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/notifications',
		name: 'Notifications',
		layout: DefaultLayout,
		component: Notifications,
	},
	{
	    path: '/notification/:notificationId', 
	    name: 'NotificationDetail',
		layout: DefaultLayout,
	    component: NotificationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/logs',
		name: 'Logs',
		layout: DefaultLayout,
		component: Logs,
	},
	{
	    path: '/log/:logId', 
	    name: 'LogDetail',
		layout: DefaultLayout,
	    component: LogDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
