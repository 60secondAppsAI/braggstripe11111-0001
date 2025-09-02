<template> 


    <div>
        <div class="row card-container">
            <div class="col log-card" v-for="log in logs" :key="log.logId">
                <div class="log-info">
                
                         <div class="log-image">
                            <img :src="require('@/assets/a01.png')" alt="Log image" class="log-img" />
                        </div>

        		<div class="log-name"><a :href="'#log/' +  log.logId"  target="_blank" class="log-link">{{ log.eventDescription }}</a></div>
		  	        		<div class="log-detail">{{ log.eventDate }}</div>
	  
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
        logs: Array,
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

.log-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.log-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.log-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.log-info {
    margin-top: 0px;
}

.log-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.log-details p {
    margin-top: 0px;
    text-align: left;
}

.log-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.log-image {
	height: 200px;

}

.log-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
