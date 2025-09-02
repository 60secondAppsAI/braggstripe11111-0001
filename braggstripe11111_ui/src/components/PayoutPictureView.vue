<template> 


    <div>
        <div class="row card-container">
            <div class="col payout-card" v-for="payout in payouts" :key="payout.payoutId">
                <div class="payout-info">
                
                         <div class="payout-image">
                            <img :src="require('@/assets/a01.png')" alt="Payout image" class="payout-img" />
                        </div>

        		<div class="payout-name"><a :href="'#payout/' +  payout.payoutId"  target="_blank" class="payout-link">{{ payout.amount }}</a></div>
		  	        		<div class="payout-detail">{{ payout.payoutDate }}</div>
	  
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
        payouts: Array,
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

.payout-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.payout-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.payout-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.payout-info {
    margin-top: 0px;
}

.payout-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.payout-details p {
    margin-top: 0px;
    text-align: left;
}

.payout-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.payout-image {
	height: 200px;

}

.payout-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
