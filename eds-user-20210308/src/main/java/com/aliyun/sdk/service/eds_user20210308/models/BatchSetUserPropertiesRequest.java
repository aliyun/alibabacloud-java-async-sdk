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
 * {@link BatchSetUserPropertiesRequest} extends {@link RequestModel}
 *
 * <p>BatchSetUserPropertiesRequest</p>
 */
public class BatchSetUserPropertiesRequest extends Request {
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

    private BatchSetUserPropertiesRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.properties = builder.properties;
        this.users = builder.users;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchSetUserPropertiesRequest create() {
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

    public static final class Builder extends Request.Builder<BatchSetUserPropertiesRequest, Builder> {
        private String businessChannel; 
        private java.util.List<Properties> properties; 
        private java.util.List<Users> users; 

        private Builder() {
            super();
        } 

        private Builder(BatchSetUserPropertiesRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.properties = request.properties;
            this.users = request.users;
        } 

        /**
         * <p>The business channel.</p>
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
         * <p>The list of custom user properties to set.</p>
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
        public BatchSetUserPropertiesRequest build() {
            return new BatchSetUserPropertiesRequest(this);
        } 

    } 

    /**
     * 
     * {@link BatchSetUserPropertiesRequest} extends {@link TeaModel}
     *
     * <p>BatchSetUserPropertiesRequest</p>
     */
    public static class Properties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PropertyKey")
        @com.aliyun.core.annotation.Validation(required = true)
        private String propertyKey;

        @com.aliyun.core.annotation.NameInMap("PropertyValue")
        @com.aliyun.core.annotation.Validation(required = true)
        private String propertyValue;

        private Properties(Builder builder) {
            this.propertyKey = builder.propertyKey;
            this.propertyValue = builder.propertyValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Properties create() {
            return builder().build();
        }

        /**
         * @return propertyKey
         */
        public String getPropertyKey() {
            return this.propertyKey;
        }

        /**
         * @return propertyValue
         */
        public String getPropertyValue() {
            return this.propertyValue;
        }

        public static final class Builder {
            private String propertyKey; 
            private String propertyValue; 

            private Builder() {
            } 

            private Builder(Properties model) {
                this.propertyKey = model.propertyKey;
                this.propertyValue = model.propertyValue;
            } 

            /**
             * <p>The name of the custom user property.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>department</p>
             */
            public Builder propertyKey(String propertyKey) {
                this.propertyKey = propertyKey;
                return this;
            }

            /**
             * <p>The value of the custom user property.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>A</p>
             */
            public Builder propertyValue(String propertyValue) {
                this.propertyValue = propertyValue;
                return this;
            }

            public Properties build() {
                return new Properties(this);
            } 

        } 

    }
    /**
     * 
     * {@link BatchSetUserPropertiesRequest} extends {@link TeaModel}
     *
     * <p>BatchSetUserPropertiesRequest</p>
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
             * <p>The user ID.</p>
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
