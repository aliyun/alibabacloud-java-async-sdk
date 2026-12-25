// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link GetMetaAgentTrialPurchaseStatusResponseBody} extends {@link TeaModel}
 *
 * <p>GetMetaAgentTrialPurchaseStatusResponseBody</p>
 */
public class GetMetaAgentTrialPurchaseStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetMetaAgentTrialPurchaseStatusResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMetaAgentTrialPurchaseStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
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

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMessage; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetMetaAgentTrialPurchaseStatusResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The historical purchase status of the trial package for the current Alibaba Cloud account, including expired and discontinued records. This does not indicate that the current entitlements are valid.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The request is successful.</li>
         * <li><strong>false</strong>: The request fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetMetaAgentTrialPurchaseStatusResponseBody build() {
            return new GetMetaAgentTrialPurchaseStatusResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMetaAgentTrialPurchaseStatusResponseBody} extends {@link TeaModel}
     *
     * <p>GetMetaAgentTrialPurchaseStatusResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HasPurchasedTrialPackage")
        private Boolean hasPurchasedTrialPackage;

        @com.aliyun.core.annotation.NameInMap("ShouldShowInventoryReminder")
        private Boolean shouldShowInventoryReminder;

        private Data(Builder builder) {
            this.hasPurchasedTrialPackage = builder.hasPurchasedTrialPackage;
            this.shouldShowInventoryReminder = builder.shouldShowInventoryReminder;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return hasPurchasedTrialPackage
         */
        public Boolean getHasPurchasedTrialPackage() {
            return this.hasPurchasedTrialPackage;
        }

        /**
         * @return shouldShowInventoryReminder
         */
        public Boolean getShouldShowInventoryReminder() {
            return this.shouldShowInventoryReminder;
        }

        public static final class Builder {
            private Boolean hasPurchasedTrialPackage; 
            private Boolean shouldShowInventoryReminder; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.hasPurchasedTrialPackage = model.hasPurchasedTrialPackage;
                this.shouldShowInventoryReminder = model.shouldShowInventoryReminder;
            } 

            /**
             * <p>Indicates whether a trial package has been purchased, including expired and discontinued records.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasPurchasedTrialPackage(Boolean hasPurchasedTrialPackage) {
                this.hasPurchasedTrialPackage = hasPurchasedTrialPackage;
                return this;
            }

            /**
             * <p>Indicates whether to remind associated instances to perform asset inventory. The value is true if a trial package has been purchased and the current tenant has no instances with a successful inventory.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder shouldShowInventoryReminder(Boolean shouldShowInventoryReminder) {
                this.shouldShowInventoryReminder = shouldShowInventoryReminder;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
