<template> 


    <div>
        <div class="row card-container">
            <div class="col invoiceItem-card" v-for="invoiceItem in invoiceItems" :key="invoiceItem.invoiceItemId">
                <div class="invoiceItem-info">
                
                         <div class="invoiceItem-image">
                            <img :src="require('@/assets/a01.png')" alt="InvoiceItem image" class="invoiceItem-img" />
                        </div>

        		<div class="invoiceItem-name"><a :href="'#invoiceItem/' +  invoiceItem.invoiceItemId"  target="_blank" class="invoiceItem-link">{{ invoiceItem.description }}</a></div>
		  	        		<div class="invoiceItem-detail">{{ invoiceItem.amount }}</div>
	  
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
        invoiceItems: Array,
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

.invoiceItem-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.invoiceItem-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.invoiceItem-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.invoiceItem-info {
    margin-top: 0px;
}

.invoiceItem-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.invoiceItem-details p {
    margin-top: 0px;
    text-align: left;
}

.invoiceItem-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.invoiceItem-image {
	height: 200px;

}

.invoiceItem-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
