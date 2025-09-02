import http from "../http-common"; 

class BalanceService {
  getAllBalances(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/balance/balances`, searchDTO);
  }
 

  get(balanceId) {
    return this.getRequest(`/balance/${balanceId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/balance?field=${matchData}`, null);
  }

  addBalance(data) {
    return http.post("/balance/addBalance", data);
  }

  update(data) {
  	return http.post("/balance/updateBalance", data);
  }
  
  uploadImage(data,balanceId) {
  	return http.postForm("/balance/uploadImage/"+balanceId, data);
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

export default new BalanceService();
