<template> 


    <div>
        <div class="row card-container">
            <div class="col taxRate-card" v-for="taxRate in taxRates" :key="taxRate.taxRateId">
                <div class="taxRate-info">
                
                         <div class="taxRate-image">
                            <img :src="require('@/assets/a01.png')" alt="TaxRate image" class="taxRate-img" />
                        </div>

        		<div class="taxRate-name"><a :href="'#taxRate/' +  taxRate.taxRateId"  target="_blank" class="taxRate-link">{{ taxRate.percentage }}</a></div>
		  	        		<div class="taxRate-detail">{{ taxRate.jurisdiction }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        taxRates: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.taxRate-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.taxRate-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.taxRate-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.taxRate-info {
    margin-top: 0px;
}

.taxRate-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.taxRate-details p {
    margin-top: 0px;
    text-align: left;
}

.taxRate-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.taxRate-image {
	height: 200px;

}

.taxRate-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
