var app = angular.module('feedbackApp', ['ngRoute']);

app.config(function($routeProvider) {
   $routeProvider
       .when('/submit', {
           templateUrl: 'feedback-form.html',
           controller: 'FeedbackFormController'
       })
       .when('/admin', {
           templateUrl: 'feedback-list.html',
           controller: 'FeedbackListController'
       })
       .otherwise({redirectTo: '/submit'});
});