
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Fees</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalFees = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalFees">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Fee</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="FeeId" type="text" placeholder="Enter FeeId" v-model="feeToAdd.feeId"></base-input>
  <base-input label="Amount" type="text" placeholder="Enter Amount" v-model="feeToAdd.amount"></base-input>
  <base-input label="FeeDate" type="text" placeholder="Enter FeeDate" v-model="feeToAdd.feeDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Fees</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="fees" :row-key="record => record.FeeId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="feeId" slot-scope="dataIndex">
	              	<router-link  :to="`/fee/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <FeePictureView :fees="fees" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import FeeService from "../services/FeeService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import FeePictureView from './FeePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const feesColumns = [
  "feeId",
  "feeId"
]

export default {
  props: {
    fees: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    FeePictureView
  },

  data() {
    return {
      modalFees: false,
        isTableView: false,

      columns: [
        {
          title: 'Fee Id',
		dataIndex: 'feeId',
          visible: true,
          scopedSlots: { customRender: 'feeId' },
          sorter: true
          //sorter: (a, b) => a.feeId - b.feeId,
          //sorter: (a, b) => a.feeId.localeCompare(b.feeId),
        },
        {
          title: 'Amount',
		dataIndex: 'amount',
          visible: true,
          scopedSlots: { customRender: 'amount' },
          sorter: true
          //sorter: (a, b) => a.amount - b.amount,
          //sorter: (a, b) => a.amount.localeCompare(b.amount),
        },
        {
          title: 'Fee Date',
		dataIndex: 'feeDate',
          visible: true,
          scopedSlots: { customRender: 'feeDate' },
          sorter: true
          //sorter: (a, b) => a.feeDate - b.feeDate,
          //sorter: (a, b) => a.feeDate.localeCompare(b.feeDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} fees`,
			},

			fees: [],
			feeToAdd: {},

			feesTable: {
				columns: [...feesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'feeId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForFeesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderFeesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let feesTableData = [];
			for (let i = 0; i < this.fees.length; i++) {
				feesTableData.push({
					id: i,
					feeId: this.fees[i].feeId,
					feeId: this.fees[i].feeId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-fees', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToAccountDetail(id) {
	      this.$router.push({ name: 'AccountDetail', params: { accountId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToPaymentMethodDetail(id) {
	      this.$router.push({ name: 'PaymentMethodDetail', params: { paymentMethodId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
	    routingToInvoiceDetail(id) {
	      this.$router.push({ name: 'InvoiceDetail', params: { invoiceId: id.toString() }})
	    },
	    routingToSubscriptionDetail(id) {
	      this.$router.push({ name: 'SubscriptionDetail', params: { subscriptionId: id.toString() }})
	    },
	    routingToInvoiceItemDetail(id) {
	      this.$router.push({ name: 'InvoiceItemDetail', params: { invoiceItemId: id.toString() }})
	    },
	    routingToProductDetail(id) {
	      this.$router.push({ name: 'ProductDetail', params: { productId: id.toString() }})
	    },
	    routingToOrderDetail(id) {
	      this.$router.push({ name: 'OrderDetail', params: { orderId: id.toString() }})
	    },
	    routingToOrderItemDetail(id) {
	      this.$router.push({ name: 'OrderItemDetail', params: { orderItemId: id.toString() }})
	    },
	    routingToBalanceDetail(id) {
	      this.$router.push({ name: 'BalanceDetail', params: { balanceId: id.toString() }})
	    },
	    routingToPayoutDetail(id) {
	      this.$router.push({ name: 'PayoutDetail', params: { payoutId: id.toString() }})
	    },
	    routingToRefundDetail(id) {
	      this.$router.push({ name: 'RefundDetail', params: { refundId: id.toString() }})
	    },
	    routingToDisputeDetail(id) {
	      this.$router.push({ name: 'DisputeDetail', params: { disputeId: id.toString() }})
	    },
	    routingToFeeDetail(id) {
	      this.$router.push({ name: 'FeeDetail', params: { feeId: id.toString() }})
	    },
	    routingToTaxRateDetail(id) {
	      this.$router.push({ name: 'TaxRateDetail', params: { taxRateId: id.toString() }})
	    },
	    routingToCouponDetail(id) {
	      this.$router.push({ name: 'CouponDetail', params: { couponId: id.toString() }})
	    },
	    routingToPromotionDetail(id) {
	      this.$router.push({ name: 'PromotionDetail', params: { promotionId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToLogDetail(id) {
	      this.$router.push({ name: 'LogDetail', params: { logId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalFees = false;
	
	      const currentDate = new Date().getTime();
	      this.feeToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.feeToAdd);
	      console.log(jsonData);
	      
	      const res = await FeeService.addFee(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderFeesTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.fee-link {
	color: #11ba81;
}

</style>
