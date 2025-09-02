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
            <taxRate-table
            v-if="taxRates && taxRates.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:taxRates="taxRates"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-tax-rates="getAllTaxRates"
             >

            </taxRate-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import TaxRateTable from "@/components/TaxRateTable";
import TaxRateService from "../services/TaxRateService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    TaxRateTable,
  },
  data() {
    return {
      taxRates: [],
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
    async getAllTaxRates(sortBy='taxRateId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await TaxRateService.getAllTaxRates(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.taxRates.length) {
					this.taxRates = response.data.taxRates;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching taxRates:", error);
        }
        
      } catch (error) {
        console.error("Error fetching taxRate details:", error);
      }
    },
  },
  mounted() {
    this.getAllTaxRates();
  },
  created() {
    this.$root.$on('searchQueryForTaxRatesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllTaxRates();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllTaxRates('taxRateId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
