**Test Plan for Migrated Java Project**

**Unit Test Inventory:**

1. `AttendanceController`:
	* `buildSummary` method:
		+ Test with different count values (1, 2, 3)
		+ Test with different source values ("Manual", "Automatic")
	* `sendAttendanceEmailHtml` method:
		+ Test with valid input parameters
		+ Test with invalid input parameters (e.g. null, empty strings)
2. `AttendanceCronPM`:
	* `sendDailyEmail` method:
		+ Test with valid input parameters
		+ Test with invalid input parameters (e.g. null, empty strings)
3. `AttendanceService`:
	* Test methods for retrieving attendance records
	* Test methods for updating attendance records
4. `WeeklyAttendanceReportService`:
	* Test methods for generating weekly attendance reports
5. `EmailService`:
	* Test methods for sending emails
6. `SoapClient`:
	* Test methods for sending and receiving SOAP messages
7. `SoapParser`:
	* Test methods for parsing SOAP messages

**Automated Test Plan:**

1. Integration tests:
	* Test API endpoints for attendance records
	* Test API endpoints for weekly attendance reports
	* Test API endpoints for sending emails
2. Regression suite:
	* Test that attendance records are correctly updated
	* Test that weekly attendance reports are correctly generated
	* Test that emails are correctly sent

**Manual Test Cases:**

1. Top user flows:
	* Test attendance record creation and update
	* Test weekly attendance report generation
	* Test email sending
2. Test cases for migrated features:
	* Test that attendance records are correctly migrated from old system
	* Test that weekly attendance reports are correctly generated from migrated data

**Version-Migration Focus:**

1. Tests likely to break due to dependency/runtime version changes:
	* Tests that use deprecated classes or methods
	* Tests that rely on specific versions of external libraries
	* Tests that use outdated APIs or protocols

**Test Data:**

1. Test data for attendance records:
	* Test data for weekly attendance reports
	* Test data for email sending

**Test Environment:**

1. Test environment for Java project:
	* Test environment for Spring Boot application
	* Test environment for external services (e.g. email, SOAP)

**Test Schedule:**

1. Test schedule for migrated Java project:
	* Test schedule for unit tests
	* Test schedule for integration tests
	* Test schedule for regression suite
	* Test schedule for manual test cases