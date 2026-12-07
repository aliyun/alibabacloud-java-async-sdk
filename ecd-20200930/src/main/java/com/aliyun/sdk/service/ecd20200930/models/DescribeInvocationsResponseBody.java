// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link DescribeInvocationsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeInvocationsResponseBody</p>
 */
public class DescribeInvocationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Invocations")
    private java.util.List<Invocations> invocations;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeInvocationsResponseBody(Builder builder) {
        this.invocations = builder.invocations;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeInvocationsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return invocations
     */
    public java.util.List<Invocations> getInvocations() {
        return this.invocations;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Invocations> invocations; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeInvocationsResponseBody model) {
            this.invocations = model.invocations;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The array of script execution records.</p>
         */
        public Builder invocations(java.util.List<Invocations> invocations) {
            this.invocations = invocations;
            return this;
        }

        /**
         * <p>The pagination token returned by the current call.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAV3MpHK1AP0pfERHZN5pu6nmB7qrRFJ8vmttjxPL****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeInvocationsResponseBody build() {
            return new DescribeInvocationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeInvocationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInvocationsResponseBody</p>
     */
    public static class InvokeDesktops extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("DesktopId")
        private String desktopId;

        @com.aliyun.core.annotation.NameInMap("DesktopName")
        private String desktopName;

        @com.aliyun.core.annotation.NameInMap("Dropped")
        private Integer dropped;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorInfo")
        private String errorInfo;

        @com.aliyun.core.annotation.NameInMap("ExitCode")
        private Long exitCode;

        @com.aliyun.core.annotation.NameInMap("FinishTime")
        private String finishTime;

        @com.aliyun.core.annotation.NameInMap("InvocationStatus")
        private String invocationStatus;

        @com.aliyun.core.annotation.NameInMap("JvsAgentId")
        private String jvsAgentId;

        @com.aliyun.core.annotation.NameInMap("Output")
        private String output;

        @com.aliyun.core.annotation.NameInMap("Repeats")
        private Integer repeats;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("StopTime")
        private String stopTime;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        private InvokeDesktops(Builder builder) {
            this.creationTime = builder.creationTime;
            this.desktopId = builder.desktopId;
            this.desktopName = builder.desktopName;
            this.dropped = builder.dropped;
            this.errorCode = builder.errorCode;
            this.errorInfo = builder.errorInfo;
            this.exitCode = builder.exitCode;
            this.finishTime = builder.finishTime;
            this.invocationStatus = builder.invocationStatus;
            this.jvsAgentId = builder.jvsAgentId;
            this.output = builder.output;
            this.repeats = builder.repeats;
            this.startTime = builder.startTime;
            this.stopTime = builder.stopTime;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InvokeDesktops create() {
            return builder().build();
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return desktopId
         */
        public String getDesktopId() {
            return this.desktopId;
        }

        /**
         * @return desktopName
         */
        public String getDesktopName() {
            return this.desktopName;
        }

        /**
         * @return dropped
         */
        public Integer getDropped() {
            return this.dropped;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorInfo
         */
        public String getErrorInfo() {
            return this.errorInfo;
        }

        /**
         * @return exitCode
         */
        public Long getExitCode() {
            return this.exitCode;
        }

        /**
         * @return finishTime
         */
        public String getFinishTime() {
            return this.finishTime;
        }

        /**
         * @return invocationStatus
         */
        public String getInvocationStatus() {
            return this.invocationStatus;
        }

        /**
         * @return jvsAgentId
         */
        public String getJvsAgentId() {
            return this.jvsAgentId;
        }

        /**
         * @return output
         */
        public String getOutput() {
            return this.output;
        }

        /**
         * @return repeats
         */
        public Integer getRepeats() {
            return this.repeats;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        /**
         * @return stopTime
         */
        public String getStopTime() {
            return this.stopTime;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String creationTime; 
            private String desktopId; 
            private String desktopName; 
            private Integer dropped; 
            private String errorCode; 
            private String errorInfo; 
            private Long exitCode; 
            private String finishTime; 
            private String invocationStatus; 
            private String jvsAgentId; 
            private String output; 
            private Integer repeats; 
            private String startTime; 
            private String stopTime; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(InvokeDesktops model) {
                this.creationTime = model.creationTime;
                this.desktopId = model.desktopId;
                this.desktopName = model.desktopName;
                this.dropped = model.dropped;
                this.errorCode = model.errorCode;
                this.errorInfo = model.errorInfo;
                this.exitCode = model.exitCode;
                this.finishTime = model.finishTime;
                this.invocationStatus = model.invocationStatus;
                this.jvsAgentId = model.jvsAgentId;
                this.output = model.output;
                this.repeats = model.repeats;
                this.startTime = model.startTime;
                this.stopTime = model.stopTime;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The time when the script process was created. The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-20T06:15:54Z</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The ID of the cloud desktop.</p>
             * 
             * <strong>example:</strong>
             * <p>ecd-7w78ozhjcwa3u****</p>
             */
            public Builder desktopId(String desktopId) {
                this.desktopId = desktopId;
                return this;
            }

            /**
             * <p>The name of the cloud desktop.</p>
             * 
             * <strong>example:</strong>
             * <p>demo1234</p>
             */
            public Builder desktopName(String desktopName) {
                this.desktopName = desktopName;
                return this;
            }

            /**
             * <p>The length of the truncated and discarded text when the text length in the Output field exceeds 24 KB.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder dropped(Integer dropped) {
                this.dropped = dropped;
                return this;
            }

            /**
             * <p>The error code for the failure to deliver or execute the command. Valid values:</p>
             * <ul>
             * <li>Empty: The command runs normally.</li>
             * <li>InstanceNotExists: The specified cloud desktop does not exist or has been released.</li>
             * <li>InstanceReleased: The cloud desktop was released during the task execution.</li>
             * <li>InstanceNotRunning: The cloud desktop was not running when the task was created.</li>
             * <li>CommandNotApplicable: The command is not applicable to the specified cloud desktop.</li>
             * <li>ClientNotRunning: The Cloud Assistant client is not running.</li>
             * <li>ClientNotResponse: The Cloud Assistant client is not responding.</li>
             * <li>ClientIsUpgrading: The Cloud Assistant client is being upgraded.</li>
             * <li>ClientNeedUpgrade: The Cloud Assistant client needs to be upgraded.</li>
             * <li>DeliveryTimeout: The command delivery timed out.</li>
             * <li>ExecutionTimeout: The command execution timed out.</li>
             * <li>ExecutionException: An exception occurred during command execution.</li>
             * <li>ExecutionInterrupted: The command execution task was interrupted.</li>
             * <li>ExitCodeNonzero: The command execution completed, but the exit code is not 0.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>InstanceNotExists</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The details about the failure to deliver or execute the command. Valid values:</p>
             * <ul>
             * <li>Empty: The command runs normally.</li>
             * <li>the specified instance does not exists: The specified cloud desktop does not exist or has been released.</li>
             * <li>the instance has released when create task: The cloud desktop was released during the task execution.</li>
             * <li>the instance is not running when create task: The cloud desktop was not running when the task was created.</li>
             * <li>the command is not applicable: The command is not applicable to the specified cloud desktop.</li>
             * <li>the aliyun service is not running on the instance: The Cloud Assistant client is not running.</li>
             * <li>the aliyun service in the instance does not response: The Cloud Assistant client is not responding.</li>
             * <li>the aliyun service in the instance is upgrading now: The Cloud Assistant client is being upgraded.</li>
             * <li>the aliyun service in the instance need upgrade: The Cloud Assistant client needs to be upgraded.</li>
             * <li>the command delivery has been timeout: The command delivery timed out.</li>
             * <li>the command execution has been timeout: The command execution timed out.</li>
             * <li>the command execution got an exception: An exception occurred during command execution.</li>
             * <li>the command execution has been interrupted: The command execution task was interrupted.</li>
             * <li>the command execution exit code is not zero: The command execution completed, but the exit code is not 0.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>The specified instance does not exist.</p>
             */
            public Builder errorInfo(String errorInfo) {
                this.errorInfo = errorInfo;
                return this;
            }

            /**
             * <p>The exit code of the script process.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder exitCode(Long exitCode) {
                this.exitCode = exitCode;
                return this;
            }

            /**
             * <p>The end time of the script process. The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-20T06:15:56Z</p>
             */
            public Builder finishTime(String finishTime) {
                this.finishTime = finishTime;
                return this;
            }

            /**
             * <p>The script execution status of a single cloud desktop.</p>
             * 
             * <strong>example:</strong>
             * <p>Success</p>
             */
            public Builder invocationStatus(String invocationStatus) {
                this.invocationStatus = invocationStatus;
                return this;
            }

            /**
             * <p>The JVS agent ID.</p>
             * 
             * <strong>example:</strong>
             * <p>jvs-7xjos2l****</p>
             */
            public Builder jvsAgentId(String jvsAgentId) {
                this.jvsAgentId = jvsAgentId;
                return this;
            }

            /**
             * <p>The output information of the script process.</p>
             * <ul>
             * <li>If the <code>IncludeOutput</code> request parameter is set to false, Output is not returned.</li>
             * <li>If the <code>ContentEncoding</code> request parameter is set to Base64, Output is the output information encoded in Base64.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>OutPutTestmsg</p>
             */
            public Builder output(String output) {
                this.output = output;
                return this;
            }

            /**
             * <p>The number of times the command was executed on the cloud desktop.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder repeats(Integer repeats) {
                this.repeats = repeats;
                return this;
            }

            /**
             * <p>The time when the script process started to execute on the cloud desktop. The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-20T06:15:55Z</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The time when the execution was stopped if the StopInvocation operation was called. The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-25T09:15:47Z</p>
             */
            public Builder stopTime(String stopTime) {
                this.stopTime = stopTime;
                return this;
            }

            /**
             * <p>The time when the task status was updated. The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-25T06:15:56Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public InvokeDesktops build() {
                return new InvokeDesktops(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeInvocationsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeInvocationsResponseBody</p>
     */
    public static class Invocations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CommandContent")
        private String commandContent;

        @com.aliyun.core.annotation.NameInMap("CommandType")
        private String commandType;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("DesktopScenario")
        private String desktopScenario;

        @com.aliyun.core.annotation.NameInMap("EndUserId")
        private String endUserId;

        @com.aliyun.core.annotation.NameInMap("InvocationStatus")
        private String invocationStatus;

        @com.aliyun.core.annotation.NameInMap("InvokeDesktopCount")
        private Integer invokeDesktopCount;

        @com.aliyun.core.annotation.NameInMap("InvokeDesktopSucceedCount")
        private Integer invokeDesktopSucceedCount;

        @com.aliyun.core.annotation.NameInMap("InvokeDesktops")
        private java.util.List<InvokeDesktops> invokeDesktops;

        @com.aliyun.core.annotation.NameInMap("InvokeId")
        private String invokeId;

        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        private Invocations(Builder builder) {
            this.commandContent = builder.commandContent;
            this.commandType = builder.commandType;
            this.creationTime = builder.creationTime;
            this.desktopScenario = builder.desktopScenario;
            this.endUserId = builder.endUserId;
            this.invocationStatus = builder.invocationStatus;
            this.invokeDesktopCount = builder.invokeDesktopCount;
            this.invokeDesktopSucceedCount = builder.invokeDesktopSucceedCount;
            this.invokeDesktops = builder.invokeDesktops;
            this.invokeId = builder.invokeId;
            this.jobId = builder.jobId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Invocations create() {
            return builder().build();
        }

        /**
         * @return commandContent
         */
        public String getCommandContent() {
            return this.commandContent;
        }

        /**
         * @return commandType
         */
        public String getCommandType() {
            return this.commandType;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return desktopScenario
         */
        public String getDesktopScenario() {
            return this.desktopScenario;
        }

        /**
         * @return endUserId
         */
        public String getEndUserId() {
            return this.endUserId;
        }

        /**
         * @return invocationStatus
         */
        public String getInvocationStatus() {
            return this.invocationStatus;
        }

        /**
         * @return invokeDesktopCount
         */
        public Integer getInvokeDesktopCount() {
            return this.invokeDesktopCount;
        }

        /**
         * @return invokeDesktopSucceedCount
         */
        public Integer getInvokeDesktopSucceedCount() {
            return this.invokeDesktopSucceedCount;
        }

        /**
         * @return invokeDesktops
         */
        public java.util.List<InvokeDesktops> getInvokeDesktops() {
            return this.invokeDesktops;
        }

        /**
         * @return invokeId
         */
        public String getInvokeId() {
            return this.invokeId;
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        public static final class Builder {
            private String commandContent; 
            private String commandType; 
            private String creationTime; 
            private String desktopScenario; 
            private String endUserId; 
            private String invocationStatus; 
            private Integer invokeDesktopCount; 
            private Integer invokeDesktopSucceedCount; 
            private java.util.List<InvokeDesktops> invokeDesktops; 
            private String invokeId; 
            private String jobId; 

            private Builder() {
            } 

            private Builder(Invocations model) {
                this.commandContent = model.commandContent;
                this.commandType = model.commandType;
                this.creationTime = model.creationTime;
                this.desktopScenario = model.desktopScenario;
                this.endUserId = model.endUserId;
                this.invocationStatus = model.invocationStatus;
                this.invokeDesktopCount = model.invokeDesktopCount;
                this.invokeDesktopSucceedCount = model.invokeDesktopSucceedCount;
                this.invokeDesktops = model.invokeDesktops;
                this.invokeId = model.invokeId;
                this.jobId = model.jobId;
            } 

            /**
             * <p>The script content, which is encoded in Base64 before transmission.</p>
             * 
             * <strong>example:</strong>
             * <p>cnBtIC1xYSB8IGdyZXAgdnNm****</p>
             */
            public Builder commandContent(String commandContent) {
                this.commandContent = commandContent;
                return this;
            }

            /**
             * <p>The script type.</p>
             * 
             * <strong>example:</strong>
             * <p>RunPowerShellScript</p>
             */
            public Builder commandType(String commandType) {
                this.commandType = commandType;
                return this;
            }

            /**
             * <p>The time when the task was created. The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-19T09:15:46Z</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The cloud desktop scenario. Valid values:</p>
             * <ul>
             * <li>Classic: The classic cloud desktop scenario.</li>
             * <li>JvsClaw: The JVS Claw cloud desktop scenario.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Classic</p>
             */
            public Builder desktopScenario(String desktopScenario) {
                this.desktopScenario = desktopScenario;
                return this;
            }

            /**
             * <p>The ID of the end user.</p>
             * 
             * <strong>example:</strong>
             * <p>User1</p>
             */
            public Builder endUserId(String endUserId) {
                this.endUserId = endUserId;
                return this;
            }

            /**
             * <p>The overall execution status of the script. The overall execution status depends on the combined execution status of all cloud desktops in the current invocation. Valid values:</p>
             * <ul>
             * <li>Pending: The system is verifying or sending the command. If the script execution status of at least one cloud desktop is Pending, the overall execution status is Pending.</li>
             * <li>Running: The command is running on the cloud desktops. If the script execution status of at least one cloud desktop is Running, the overall execution status is Running.</li>
             * <li>Success: The script execution status on all cloud desktops is Stopped or Success, and the script execution status on at least one cloud desktop is Success. In this case, the overall execution status is Success.</li>
             * <li>Failed: The script execution status on all cloud desktops is Stopped or Failed. In this case, the overall execution status is Failed. If the script execution status on a cloud desktop is one of the following, the returned value is Failed:<ul>
             * <li>Invalid: Command verification failed.</li>
             * <li>Aborted: Command sending failed.</li>
             * <li>Failed: Command execution completed but the exit code is not 0.</li>
             * <li>Timeout: Command execution timed out.</li>
             * <li>Error: An exception occurred during command execution.</li>
             * </ul>
             * </li>
             * <li>Stopping: The task is being stopped. If the script execution status of at least one instance is Stopping, the overall execution status is Stopping.</li>
             * <li>Stopped: The task is stopped. If the script execution status of all instances is Stopped, the overall execution status is Stopped. If the script execution status on an instance is one of the following, the returned value is Stopped:<ul>
             * <li>Cancelled: The task is canceled.</li>
             * <li>Terminated: The task is terminated.</li>
             * </ul>
             * </li>
             * <li>PartialFailed: The execution succeeded on some instances and failed on others. If the script execution status of all instances is Success, Failed, or Stopped, the overall execution status is PartialFailed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Pending</p>
             */
            public Builder invocationStatus(String invocationStatus) {
                this.invocationStatus = invocationStatus;
                return this;
            }

            /**
             * <p>The total number of cloud desktops on which the script is executed.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder invokeDesktopCount(Integer invokeDesktopCount) {
                this.invokeDesktopCount = invokeDesktopCount;
                return this;
            }

            /**
             * <p>The total number of cloud desktops on which the script is successfully executed.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder invokeDesktopSucceedCount(Integer invokeDesktopSucceedCount) {
                this.invokeDesktopSucceedCount = invokeDesktopSucceedCount;
                return this;
            }

            /**
             * <p>The list of target cloud desktops for execution.</p>
             */
            public Builder invokeDesktops(java.util.List<InvokeDesktops> invokeDesktops) {
                this.invokeDesktops = invokeDesktops;
                return this;
            }

            /**
             * <p>The execution ID.</p>
             * 
             * <strong>example:</strong>
             * <p>t-hz0jdfwd9f****</p>
             */
            public Builder invokeId(String invokeId) {
                this.invokeId = invokeId;
                return this;
            }

            /**
             * <p>The ID of the command task, which starts with ct-.
             * The ID of the first task in the invocation record.</p>
             * 
             * <strong>example:</strong>
             * <p>ct-0bf5d87fmqqmgxxxx</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            public Invocations build() {
                return new Invocations(this);
            } 

        } 

    }
}
