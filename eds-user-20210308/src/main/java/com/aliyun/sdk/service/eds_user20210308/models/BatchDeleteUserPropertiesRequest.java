// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link BatchDeleteUserPropertiesRequest} extends {@link RequestModel}
 *
 * <p>BatchDeleteUserPropertiesRequest</p>
 */
public class BatchDeleteUserPropertiesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Properties")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Properties> properties;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Users")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Users> users;

    private BatchDeleteUserPropertiesRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.properties = builder.properties;
        this.users = builder.users;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchDeleteUserPropertiesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return properties
     */
    public java.util.List<Properties> getProperties() {
        return this.properties;
    }

    /**
     * @return users
     */
    public java.util.List<Users> getUsers() {
        return this.users;
    }

    public static final class Builder extends Request.Builder<BatchDeleteUserPropertiesRequest, Builder> {
        private String businessChannel; 
        private java.util.List<Properties> properties; 
        private java.util.List<Users> users; 

        private Builder() {
            super();
        } 

        private Builder(BatchDeleteUserPropertiesRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.properties = request.properties;
            this.users = request.users;
        } 

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The list of custom property values to remove.</p>
         * <p>This parameter is required.</p>
         */
        public Builder properties(java.util.List<Properties> properties) {
            this.putQueryParameter("Properties", properties);
            this.properties = properties;
            return this;
        }

        /**
         * <p>The list of target users.</p>
         * <p>This parameter is required.</p>
         */
        public Builder users(java.util.List<Users> users) {
            this.putQueryParameter("Users", users);
            this.users = users;
            return this;
        }

        @Override
        public BatchDeleteUserPropertiesRequest build() {
            return new BatchDeleteUserPropertiesRequest(this);
        } 

    } 

    /**
     * 
     * {@link BatchDeleteUserPropertiesRequest} extends {@link TeaModel}
     *
     * <p>BatchDeleteUserPropertiesRequest</p>
     */
    public static class Properties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PropertyId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long propertyId;

        @com.aliyun.core.annotation.NameInMap("PropertyValueId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long propertyValueId;

        private Properties(Builder builder) {
            this.propertyId = builder.propertyId;
            this.propertyValueId = builder.propertyValueId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Properties create() {
            return builder().build();
        }

        /**
         * @return propertyId
         */
        public Long getPropertyId() {
            return this.propertyId;
        }

        /**
         * @return propertyValueId
         */
        public Long getPropertyValueId() {
            return this.propertyValueId;
        }

        public static final class Builder {
            private Long propertyId; 
            private Long propertyValueId; 

            private Builder() {
            } 

            private Builder(Properties model) {
                this.propertyId = model.propertyId;
                this.propertyValueId = model.propertyValueId;
            } 

            /**
             * <p>The ID of the custom property.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder propertyId(Long propertyId) {
                this.propertyId = propertyId;
                return this;
            }

            /**
             * <p>The ID of the custom property value.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>42</p>
             */
            public Builder propertyValueId(Long propertyValueId) {
                this.propertyValueId = propertyValueId;
                return this;
            }

            public Properties build() {
                return new Properties(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchDeleteUserPropertiesRequest} extends {@link TeaModel}
     *
     * <p>BatchDeleteUserPropertiesRequest</p>
     */
    public static class Users extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UserId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long userId;

        @com.aliyun.core.annotation.NameInMap("UserName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String userName;

        private Users(Builder builder) {
            this.userId = builder.userId;
            this.userName = builder.userName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Users create() {
            return builder().build();
        }

        /**
         * @return userId
         */
        public Long getUserId() {
            return this.userId;
        }

        /**
         * @return userName
         */
        public String getUserName() {
            return this.userName;
        }

        public static final class Builder {
            private Long userId; 
            private String userName; 

            private Builder() {
            } 

            private Builder(Users model) {
                this.userId = model.userId;
                this.userName = model.userName;
            } 

            /**
             * <p>The ID of the user.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>111****</p>
             */
            public Builder userId(Long userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The username.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>alice</p>
             */
            public Builder userName(String userName) {
                this.userName = userName;
                return this;
            }

            public Users build() {
                return new Users(this);
            } 

        } 

    }
}
