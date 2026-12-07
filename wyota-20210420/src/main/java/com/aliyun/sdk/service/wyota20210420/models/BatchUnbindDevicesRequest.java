// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link BatchUnbindDevicesRequest} extends {@link RequestModel}
 *
 * <p>BatchUnbindDevicesRequest</p>
 */
public class BatchUnbindDevicesRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BatchUnbindDevicesParams")
    private java.util.List<BatchUnbindDevicesParams> batchUnbindDevicesParams;

    private BatchUnbindDevicesRequest(Builder builder) {
        super(builder);
        this.batchUnbindDevicesParams = builder.batchUnbindDevicesParams;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchUnbindDevicesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return batchUnbindDevicesParams
     */
    public java.util.List<BatchUnbindDevicesParams> getBatchUnbindDevicesParams() {
        return this.batchUnbindDevicesParams;
    }

    public static final class Builder extends Request.Builder<BatchUnbindDevicesRequest, Builder> {
        private java.util.List<BatchUnbindDevicesParams> batchUnbindDevicesParams; 

        private Builder() {
            super();
        } 

        private Builder(BatchUnbindDevicesRequest request) {
            super(request);
            this.batchUnbindDevicesParams = request.batchUnbindDevicesParams;
        } 

        /**
         * <p>The user information.</p>
         */
        public Builder batchUnbindDevicesParams(java.util.List<BatchUnbindDevicesParams> batchUnbindDevicesParams) {
            this.putBodyParameter("BatchUnbindDevicesParams", batchUnbindDevicesParams);
            this.batchUnbindDevicesParams = batchUnbindDevicesParams;
            return this;
        }

        @Override
        public BatchUnbindDevicesRequest build() {
            return new BatchUnbindDevicesRequest(this);
        } 

    } 

    /**
     * 
     * {@link BatchUnbindDevicesRequest} extends {@link TeaModel}
     *
     * <p>BatchUnbindDevicesRequest</p>
     */
    public static class BatchUnbindDevicesParams extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AcceptLanguage")
        private String acceptLanguage;

        @com.aliyun.core.annotation.NameInMap("AdDomain")
        private String adDomain;

        @com.aliyun.core.annotation.NameInMap("DirectoryId")
        private String directoryId;

        @com.aliyun.core.annotation.NameInMap("EndUserId")
        private String endUserId;

        @com.aliyun.core.annotation.NameInMap("UserType")
        private String userType;

        private BatchUnbindDevicesParams(Builder builder) {
            this.acceptLanguage = builder.acceptLanguage;
            this.adDomain = builder.adDomain;
            this.directoryId = builder.directoryId;
            this.endUserId = builder.endUserId;
            this.userType = builder.userType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BatchUnbindDevicesParams create() {
            return builder().build();
        }

        /**
         * @return acceptLanguage
         */
        public String getAcceptLanguage() {
            return this.acceptLanguage;
        }

        /**
         * @return adDomain
         */
        public String getAdDomain() {
            return this.adDomain;
        }

        /**
         * @return directoryId
         */
        public String getDirectoryId() {
            return this.directoryId;
        }

        /**
         * @return endUserId
         */
        public String getEndUserId() {
            return this.endUserId;
        }

        /**
         * @return userType
         */
        public String getUserType() {
            return this.userType;
        }

        public static final class Builder {
            private String acceptLanguage; 
            private String adDomain; 
            private String directoryId; 
            private String endUserId; 
            private String userType; 

            private Builder() {
            } 

            private Builder(BatchUnbindDevicesParams model) {
                this.acceptLanguage = model.acceptLanguage;
                this.adDomain = model.adDomain;
                this.directoryId = model.directoryId;
                this.endUserId = model.endUserId;
                this.userType = model.userType;
            } 

            /**
             * <p>The language identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>zh-CN</p>
             */
            public Builder acceptLanguage(String acceptLanguage) {
                this.acceptLanguage = acceptLanguage;
                return this;
            }

            /**
             * <p>The AD domain.</p>
             * 
             * <strong>example:</strong>
             * <p>ad.example.com</p>
             */
            public Builder adDomain(String adDomain) {
                this.adDomain = adDomain;
                return this;
            }

            /**
             * <p>The directory ID.</p>
             * 
             * <strong>example:</strong>
             * <p>d-83k2example</p>
             */
            public Builder directoryId(String directoryId) {
                this.directoryId = directoryId;
                return this;
            }

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>user-001</p>
             */
            public Builder endUserId(String endUserId) {
                this.endUserId = endUserId;
                return this;
            }

            /**
             * <p>The user type.</p>
             * 
             * <strong>example:</strong>
             * <p>SIMPLE</p>
             */
            public Builder userType(String userType) {
                this.userType = userType;
                return this;
            }

            public BatchUnbindDevicesParams build() {
                return new BatchUnbindDevicesParams(this);
            } 

        } 

    }
}
