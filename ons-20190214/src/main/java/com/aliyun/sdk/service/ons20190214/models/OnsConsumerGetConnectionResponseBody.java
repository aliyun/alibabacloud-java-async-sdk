// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ons20190214.models;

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
 * {@link OnsConsumerGetConnectionResponseBody} extends {@link TeaModel}
 *
 * <p>OnsConsumerGetConnectionResponseBody</p>
 */
public class OnsConsumerGetConnectionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private OnsConsumerGetConnectionResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OnsConsumerGetConnectionResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(OnsConsumerGetConnectionResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response data structure.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID. This is a common parameter. Each request has a unique ID that can be used to troubleshoot and locate issues.</p>
         * 
         * <strong>example:</strong>
         * <p>DE4140C7-F42D-473D-A5FF-B1E31692****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public OnsConsumerGetConnectionResponseBody build() {
            return new OnsConsumerGetConnectionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link OnsConsumerGetConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>OnsConsumerGetConnectionResponseBody</p>
     */
    public static class ConnectionDo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClientAddr")
        private String clientAddr;

        @com.aliyun.core.annotation.NameInMap("ClientId")
        private String clientId;

        @com.aliyun.core.annotation.NameInMap("Language")
        private String language;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private ConnectionDo(Builder builder) {
            this.clientAddr = builder.clientAddr;
            this.clientId = builder.clientId;
            this.language = builder.language;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConnectionDo create() {
            return builder().build();
        }

        /**
         * @return clientAddr
         */
        public String getClientAddr() {
            return this.clientAddr;
        }

        /**
         * @return clientId
         */
        public String getClientId() {
            return this.clientId;
        }

        /**
         * @return language
         */
        public String getLanguage() {
            return this.language;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String clientAddr; 
            private String clientId; 
            private String language; 
            private String version; 

            private Builder() {
            } 

            private Builder(ConnectionDo model) {
                this.clientAddr = model.clientAddr;
                this.clientId = model.clientId;
                this.language = model.language;
                this.version = model.version;
            } 

            /**
             * ClientAddr.
             */
            public Builder clientAddr(String clientAddr) {
                this.clientAddr = clientAddr;
                return this;
            }

            /**
             * ClientId.
             */
            public Builder clientId(String clientId) {
                this.clientId = clientId;
                return this;
            }

            /**
             * Language.
             */
            public Builder language(String language) {
                this.language = language;
                return this;
            }

            /**
             * Version.
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public ConnectionDo build() {
                return new ConnectionDo(this);
            } 

        } 

    }
    /**
     * 
     * {@link OnsConsumerGetConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>OnsConsumerGetConnectionResponseBody</p>
     */
    public static class ConnectionList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConnectionDo")
        private java.util.List<ConnectionDo> connectionDo;

        private ConnectionList(Builder builder) {
            this.connectionDo = builder.connectionDo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConnectionList create() {
            return builder().build();
        }

        /**
         * @return connectionDo
         */
        public java.util.List<ConnectionDo> getConnectionDo() {
            return this.connectionDo;
        }

        public static final class Builder {
            private java.util.List<ConnectionDo> connectionDo; 

            private Builder() {
            } 

            private Builder(ConnectionList model) {
                this.connectionDo = model.connectionDo;
            } 

            /**
             * ConnectionDo.
             */
            public Builder connectionDo(java.util.List<ConnectionDo> connectionDo) {
                this.connectionDo = connectionDo;
                return this;
            }

            public ConnectionList build() {
                return new ConnectionList(this);
            } 

        } 

    }
    /**
     * 
     * {@link OnsConsumerGetConnectionResponseBody} extends {@link TeaModel}
     *
     * <p>OnsConsumerGetConnectionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConnectionList")
        private ConnectionList connectionList;

        @com.aliyun.core.annotation.NameInMap("MessageModel")
        private String messageModel;

        private Data(Builder builder) {
            this.connectionList = builder.connectionList;
            this.messageModel = builder.messageModel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return connectionList
         */
        public ConnectionList getConnectionList() {
            return this.connectionList;
        }

        /**
         * @return messageModel
         */
        public String getMessageModel() {
            return this.messageModel;
        }

        public static final class Builder {
            private ConnectionList connectionList; 
            private String messageModel; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.connectionList = model.connectionList;
                this.messageModel = model.messageModel;
            } 

            /**
             * ConnectionList.
             */
            public Builder connectionList(ConnectionList connectionList) {
                this.connectionList = connectionList;
                return this;
            }

            /**
             * <p>The consumption mode. Valid values:</p>
             * <ul>
             * <li>CLUSTERING: clustered consumption.</li>
             * <li>BROADCASTING: broadcast consumption.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CLUSTERING</p>
             */
            public Builder messageModel(String messageModel) {
                this.messageModel = messageModel;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
