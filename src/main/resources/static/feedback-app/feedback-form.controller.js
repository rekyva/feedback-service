app.controller('FeedbackFormController', function ($scope, $http) {
    $scope.feedback = {};
    $scope.success = false;
    $scope.error = false;

    $scope.submitFeedback = function () {
        $http.post('http://localhost:8080/api/v1/feedbacks', $scope.feedback)
            .then(function() {
                $scope.success = true;
                $scope.error = false;
                $scope.feedback = {};
            }, function() {
                $scope.success = false;
                $scope.error = true;
            });
    }
});