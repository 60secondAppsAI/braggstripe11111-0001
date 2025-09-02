<template> 


    <div>
        <div class="row card-container">
            <div class="col balance-card" v-for="balance in balances" :key="balance.balanceId">
                <div class="balance-info">
                
                         <div class="balance-image">
                            <img :src="require('@/assets/a01.png')" alt="Balance image" class="balance-img" />
                        </div>

        		<div class="balance-name"><a :href="'#balance/' +  balance.balanceId"  target="_blank" class="balance-link">{{ balance.currentAmount }}</a></div>
		  	  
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
        balances: Array,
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

.balance-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.balance-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.balance-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.balance-info {
    margin-top: 0px;
}

.balance-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.balance-details p {
    margin-top: 0px;
    text-align: left;
}

.balance-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.balance-image {
	height: 200px;

}

.balance-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
