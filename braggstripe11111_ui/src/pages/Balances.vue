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
            <balance-table
            v-if="balances && balances.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:balances="balances"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-balances="getAllBalances"
             >

            </balance-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import BalanceTable from "@/components/BalanceTable";
import BalanceService from "../services/BalanceService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    BalanceTable,
  },
  data() {
    return {
      balances: [],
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
    async getAllBalances(sortBy='balanceId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await BalanceService.getAllBalances(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.balances.length) {
					this.balances = response.data.balances;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching balances:", error);
        }
        
      } catch (error) {
        console.error("Error fetching balance details:", error);
      }
    },
  },
  mounted() {
    this.getAllBalances();
  },
  created() {
    this.$root.$on('searchQueryForBalancesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllBalances();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllBalances('balanceId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
