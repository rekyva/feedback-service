app.controller('FeedbackListController', function($scope, $http) {
    $scope.feedbacks = [];
    $scope.filter = {
        contactType: '',
        sortDirection: 'ASC'
    };

    $scope.loadFeedbacks = function () {
        let params = {};
        if ($scope.filter.contactType) params.contactType = $scope.filter.contactType;
        if ($scope.filter.sortDirection) params.sortDirection = $scope.filter.sortDirection;

        $http.get('http://localhost:8080/api/v1/feedbacks', {params: params})
            .then(function(response) {
                $scope.feedbacks = response.data;
            });
    };

    $scope.loadFeedbacks();
});