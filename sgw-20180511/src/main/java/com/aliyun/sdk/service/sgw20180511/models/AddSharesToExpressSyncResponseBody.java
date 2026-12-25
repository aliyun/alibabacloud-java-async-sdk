// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link AddSharesToExpressSyncResponseBody} extends {@link TeaModel}
 *
 * <p>AddSharesToExpressSyncResponseBody</p>
 */
public class AddSharesToExpressSyncResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("MnsFullSyncDelay")
    private Long mnsFullSyncDelay;

    @com.aliyun.core.annotation.NameInMap("MnsInnerEndpoint")
    private String mnsInnerEndpoint;

    @com.aliyun.core.annotation.NameInMap("MnsPublicEndpoint")
    private String mnsPublicEndpoint;

    @com.aliyun.core.annotation.NameInMap("MnsQueues")
    private String mnsQueues;

    @com.aliyun.core.annotation.NameInMap("MnsTopic")
    private String mnsTopic;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    private AddSharesToExpressSyncResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.mnsFullSyncDelay = builder.mnsFullSyncDelay;
        this.mnsInnerEndpoint = builder.mnsInnerEndpoint;
        this.mnsPublicEndpoint = builder.mnsPublicEndpoint;
        this.mnsQueues = builder.mnsQueues;
        this.mnsTopic = builder.mnsTopic;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddSharesToExpressSyncResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return mnsFullSyncDelay
     */
    public Long getMnsFullSyncDelay() {
        return this.mnsFullSyncDelay;
    }

    /**
     * @return mnsInnerEndpoint
     */
    public String getMnsInnerEndpoint() {
        return this.mnsInnerEndpoint;
    }

    /**
     * @return mnsPublicEndpoint
     */
    public String getMnsPublicEndpoint() {
        return this.mnsPublicEndpoint;
    }

    /**
     * @return mnsQueues
     */
    public String getMnsQueues() {
        return this.mnsQueues;
    }

    /**
     * @return mnsTopic
     */
    public String getMnsTopic() {
        return this.mnsTopic;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private Long mnsFullSyncDelay; 
        private String mnsInnerEndpoint; 
        private String mnsPublicEndpoint; 
        private String mnsQueues; 
        private String mnsTopic; 
        private String requestId; 
        private Boolean success; 
        private String taskId; 

        private Builder() {
        } 

        private Builder(AddSharesToExpressSyncResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.mnsFullSyncDelay = model.mnsFullSyncDelay;
            this.mnsInnerEndpoint = model.mnsInnerEndpoint;
            this.mnsPublicEndpoint = model.mnsPublicEndpoint;
            this.mnsQueues = model.mnsQueues;
            this.mnsTopic = model.mnsTopic;
            this.requestId = model.requestId;
            this.success = model.success;
            this.taskId = model.taskId;
        } 

        /**
         * <p>The status code. A status code of 200 indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The description of the request result.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The latency of the first full synchronization, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>719</p>
         */
        public Builder mnsFullSyncDelay(Long mnsFullSyncDelay) {
            this.mnsFullSyncDelay = mnsFullSyncDelay;
            return this;
        }

        /**
         * <p>The internal endpoint of Simple Message Queue (formerly MNS) used by the express synchronization group.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://123.mns.cn-hangzhou-internal.aliyuncs.com/">http://123.mns.cn-hangzhou-internal.aliyuncs.com/</a></p>
         */
        public Builder mnsInnerEndpoint(String mnsInnerEndpoint) {
            this.mnsInnerEndpoint = mnsInnerEndpoint;
            return this;
        }

        /**
         * <p>The public endpoint of Simple Message Queue (formerly MNS) used by the express synchronization group.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://123.mns.cn-hangzhou.aliyuncs.com/">http://123.mns.cn-hangzhou.aliyuncs.com/</a></p>
         */
        public Builder mnsPublicEndpoint(String mnsPublicEndpoint) {
            this.mnsPublicEndpoint = mnsPublicEndpoint;
            return this;
        }

        /**
         * <p>The Simple Message Queue (formerly MNS) queues used by the express synchronization group.</p>
         * 
         * <strong>example:</strong>
         * <p>sgw-express-sync-queue-gw-0009e51kabuoty9***-341604</p>
         */
        public Builder mnsQueues(String mnsQueues) {
            this.mnsQueues = mnsQueues;
            return this;
        }

        /**
         * <p>The Simple Message Queue (formerly MNS) topic used by the express synchronization group.</p>
         * 
         * <strong>example:</strong>
         * <p>sgw-express-sync-topic-sync-0009e51kabuou08***</p>
         */
        public Builder mnsTopic(String mnsTopic) {
            this.mnsTopic = mnsTopic;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>1EDBC004-6B1C-4511-ACF5-0B4875BA3887</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The ID of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>t-0001xv7je357xr6ql***</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        public AddSharesToExpressSyncResponseBody build() {
            return new AddSharesToExpressSyncResponseBody(this);
        } 

    } 

}
