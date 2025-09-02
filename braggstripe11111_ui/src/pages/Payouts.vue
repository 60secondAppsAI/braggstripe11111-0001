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
            <payout-table
            v-if="payouts && payouts.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:payouts="payouts"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-payouts="getAllPayouts"
             >

            </payout-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PayoutTable from "@/components/PayoutTable";
import PayoutService from "../services/PayoutService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PayoutTable,
  },
  data() {
    return {
      payouts: [],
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
    async getAllPayouts(sortBy='payoutId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PayoutService.getAllPayouts(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.payouts.length) {
					this.payouts = response.data.payouts;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching payouts:", error);
        }
        
      } catch (error) {
        console.error("Error fetching payout details:", error);
      }
    },
  },
  mounted() {
    this.getAllPayouts();
  },
  created() {
    this.$root.$on('searchQueryForPayoutsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPayouts();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPayouts('payoutId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
