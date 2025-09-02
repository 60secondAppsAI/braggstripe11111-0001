<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <invoiceItem-table
            v-if="invoiceItems && invoiceItems.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:invoiceItems="invoiceItems"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-invoice-items="getAllInvoiceItems"
             >

            </invoiceItem-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import InvoiceItemTable from "@/components/InvoiceItemTable";
import InvoiceItemService from "../services/InvoiceItemService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    InvoiceItemTable,
  },
  data() {
    return {
      invoiceItems: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllInvoiceItems(sortBy='invoiceItemId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await InvoiceItemService.getAllInvoiceItems(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.invoiceItems.length) {
					this.invoiceItems = response.data.invoiceItems;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching invoiceItems:", error);
        }
        
      } catch (error) {
        console.error("Error fetching invoiceItem details:", error);
      }
    },
  },
  mounted() {
    this.getAllInvoiceItems();
  },
  created() {
    this.$root.$on('searchQueryForInvoiceItemsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllInvoiceItems();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllInvoiceItems('invoiceItemId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
