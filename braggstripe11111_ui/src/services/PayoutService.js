import http from "../http-common"; 

class PayoutService {
  getAllPayouts(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/payout/payouts`, searchDTO);
  }
 

  get(payoutId) {
    return this.getRequest(`/payout/${payoutId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/payout?field=${matchData}`, null);
  }

  addPayout(data) {
    return http.post("/payout/addPayout", data);
  }

  update(data) {
  	return http.post("/payout/updatePayout", data);
  }
  
  uploadImage(data,payoutId) {
  	return http.postForm("/payout/uploadImage/"+payoutId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new PayoutService();
