// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sasrasp20240727.models;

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
 * {@link DescribeSasEcsAttachMsgResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSasEcsAttachMsgResponseBody</p>
 */
public class DescribeSasEcsAttachMsgResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EcsAttachMsgList")
    private java.util.List<EcsAttachMsgList> ecsAttachMsgList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private DescribeSasEcsAttachMsgResponseBody(Builder builder) {
        this.ecsAttachMsgList = builder.ecsAttachMsgList;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSasEcsAttachMsgResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ecsAttachMsgList
     */
    public java.util.List<EcsAttachMsgList> getEcsAttachMsgList() {
        return this.ecsAttachMsgList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<EcsAttachMsgList> ecsAttachMsgList; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeSasEcsAttachMsgResponseBody model) {
            this.ecsAttachMsgList = model.ecsAttachMsgList;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of RASP onboarding details for the ECS asset.</p>
         */
        public Builder ecsAttachMsgList(java.util.List<EcsAttachMsgList> ecsAttachMsgList) {
            this.ecsAttachMsgList = ecsAttachMsgList;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>DF0B5683-6BD3-5FDC-AC67-774F8414DF0A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of onboarding detail records that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>289</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeSasEcsAttachMsgResponseBody build() {
            return new DescribeSasEcsAttachMsgResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSasEcsAttachMsgResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSasEcsAttachMsgResponseBody</p>
     */
    public static class EcsAttachMsgList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttachState")
        private Integer attachState;

        @com.aliyun.core.annotation.NameInMap("AttachTime")
        private Long attachTime;

        @com.aliyun.core.annotation.NameInMap("CmdLine")
        private String cmdLine;

        @com.aliyun.core.annotation.NameInMap("ErrorMsg")
        private String errorMsg;

        @com.aliyun.core.annotation.NameInMap("Pid")
        private Integer pid;

        @com.aliyun.core.annotation.NameInMap("RawMessage")
        private String rawMessage;

        private EcsAttachMsgList(Builder builder) {
            this.attachState = builder.attachState;
            this.attachTime = builder.attachTime;
            this.cmdLine = builder.cmdLine;
            this.errorMsg = builder.errorMsg;
            this.pid = builder.pid;
            this.rawMessage = builder.rawMessage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EcsAttachMsgList create() {
            return builder().build();
        }

        /**
         * @return attachState
         */
        public Integer getAttachState() {
            return this.attachState;
        }

        /**
         * @return attachTime
         */
        public Long getAttachTime() {
            return this.attachTime;
        }

        /**
         * @return cmdLine
         */
        public String getCmdLine() {
            return this.cmdLine;
        }

        /**
         * @return errorMsg
         */
        public String getErrorMsg() {
            return this.errorMsg;
        }

        /**
         * @return pid
         */
        public Integer getPid() {
            return this.pid;
        }

        /**
         * @return rawMessage
         */
        public String getRawMessage() {
            return this.rawMessage;
        }

        public static final class Builder {
            private Integer attachState; 
            private Long attachTime; 
            private String cmdLine; 
            private String errorMsg; 
            private Integer pid; 
            private String rawMessage; 

            private Builder() {
            } 

            private Builder(EcsAttachMsgList model) {
                this.attachState = model.attachState;
                this.attachTime = model.attachTime;
                this.cmdLine = model.cmdLine;
                this.errorMsg = model.errorMsg;
                this.pid = model.pid;
                this.rawMessage = model.rawMessage;
            } 

            /**
             * <p>The RASP accessed state. Valid values:</p>
             * <ul>
             * <li>0: Success.</li>
             * <li>-1: Dynamic injection exception.</li>
             * <li>-2: No RASP instance exists for the corresponding PID.</li>
             * <li>-11: Dynamic installation timeout.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder attachState(Integer attachState) {
                this.attachState = attachState;
                return this;
            }

            /**
             * <p>The RASP onboarding time. The value is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1711555200</p>
             */
            public Builder attachTime(Long attachTime) {
                this.attachTime = attachTime;
                return this;
            }

            /**
             * <p>The command line used to start the process.</p>
             * 
             * <strong>example:</strong>
             * <p>java -jar app.jar</p>
             */
            public Builder cmdLine(String cmdLine) {
                this.cmdLine = cmdLine;
                return this;
            }

            /**
             * <p>The exception information during the RASP onboarding process.</p>
             * 
             * <strong>example:</strong>
             * <p>Manually onboarded</p>
             */
            public Builder errorMsg(String errorMsg) {
                this.errorMsg = errorMsg;
                return this;
            }

            /**
             * <p>The process ID.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder pid(Integer pid) {
                this.pid = pid;
                return this;
            }

            /**
             * <p>The raw onboarding information reported by the probe in text format.</p>
             * 
             * <strong>example:</strong>
             * <p>attach success</p>
             */
            public Builder rawMessage(String rawMessage) {
                this.rawMessage = rawMessage;
                return this;
            }

            public EcsAttachMsgList build() {
                return new EcsAttachMsgList(this);
            } 

        } 

    }
}
