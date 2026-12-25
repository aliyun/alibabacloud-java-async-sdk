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
 * {@link DescribeStorageBundleResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeStorageBundleResponseBody</p>
 */
public class DescribeStorageBundleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BackendBucketRegionId")
    private String backendBucketRegionId;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("CreatedTime")
    private Long createdTime;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("StorageBundleId")
    private String storageBundleId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeStorageBundleResponseBody(Builder builder) {
        this.backendBucketRegionId = builder.backendBucketRegionId;
        this.code = builder.code;
        this.createdTime = builder.createdTime;
        this.description = builder.description;
        this.message = builder.message;
        this.name = builder.name;
        this.requestId = builder.requestId;
        this.storageBundleId = builder.storageBundleId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeStorageBundleResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return backendBucketRegionId
     */
    public String getBackendBucketRegionId() {
        return this.backendBucketRegionId;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return createdTime
     */
    public Long getCreatedTime() {
        return this.createdTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return storageBundleId
     */
    public String getStorageBundleId() {
        return this.storageBundleId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String backendBucketRegionId; 
        private String code; 
        private Long createdTime; 
        private String description; 
        private String message; 
        private String name; 
        private String requestId; 
        private String storageBundleId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeStorageBundleResponseBody model) {
            this.backendBucketRegionId = model.backendBucketRegionId;
            this.code = model.code;
            this.createdTime = model.createdTime;
            this.description = model.description;
            this.message = model.message;
            this.name = model.name;
            this.requestId = model.requestId;
            this.storageBundleId = model.storageBundleId;
            this.success = model.success;
        } 

        /**
         * <p>The region where the gateway cluster is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder backendBucketRegionId(String backendBucketRegionId) {
            this.backendBucketRegionId = backendBucketRegionId;
            return this;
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
         * <p>The UNIX timestamp when the gateway cluster was created. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1657706998</p>
         */
        public Builder createdTime(Long createdTime) {
            this.createdTime = createdTime;
            return this;
        }

        /**
         * <p>The description of the gateway cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>Test cluster</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The message that is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The name of the gateway cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>sdfa***</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>736C7733-FCED-4AFB-8407-C325F210CE03</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the gateway cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>sb-000dt67z4ijqfocpy***</p>
         */
        public Builder storageBundleId(String storageBundleId) {
            this.storageBundleId = storageBundleId;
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

        public DescribeStorageBundleResponseBody build() {
            return new DescribeStorageBundleResponseBody(this);
        } 

    } 

}
