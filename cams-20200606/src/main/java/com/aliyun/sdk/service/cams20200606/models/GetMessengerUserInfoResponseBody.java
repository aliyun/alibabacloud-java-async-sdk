// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cams20200606.models;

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
 * {@link GetMessengerUserInfoResponseBody} extends {@link TeaModel}
 *
 * <p>GetMessengerUserInfoResponseBody</p>
 */
public class GetMessengerUserInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetMessengerUserInfoResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMessengerUserInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
        private String accessDeniedDetail; 
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetMessengerUserInfoResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The access denial details.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The request status code. Valid values:</p>
         * <ul>
         * <li><p>OK: The request is successful.</p>
         * </li>
         * <li><p>Other error codes. For more information, see <a href="https://help.aliyun.com/document_detail/196974.html">Error codes</a>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Name&quot;: &quot;Test&quot;}</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The returned message.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A8831569-3D0E-5168-8E19-462ACF9DD568</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the operation is successful. Valid values:</p>
         * <ul>
         * <li><p>true: Successful.</p>
         * </li>
         * <li><p>false: Failed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetMessengerUserInfoResponseBody build() {
            return new GetMessengerUserInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMessengerUserInfoResponseBody} extends {@link TeaModel}
     *
     * <p>GetMessengerUserInfoResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Picture")
        private java.util.Map<String, ?> picture;

        private Data(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
            this.picture = builder.picture;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return picture
         */
        public java.util.Map<String, ?> getPicture() {
            return this.picture;
        }

        public static final class Builder {
            private String id; 
            private String name; 
            private java.util.Map<String, ?> picture; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.id = model.id;
                this.name = model.name;
                this.picture = model.picture;
            } 

            /**
             * <p>The personnel ID.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample value</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The name.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample value</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The image URL.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;data&quot;:{&quot;is_silhouette&quot;:false,&quot;width&quot;:50,&quot;url&quot;:&quot;<a href="https://platform-lookaside.fbsbx.com/platform/profilepic/?eai=Aa4GrcPn_GreVmnksES-ikHy_fWLYbwACaaEnVMxMwYV0XtSBJqPtoqBUH4Z6RNXYEWVqqyuQ6_T&psid=25422133907435439&height=50&width=50&ext=1797389880&hash=Afugk9UPjVZkA-OkTjSoDlf-%22,%22height%22:50%7D%7D">https://platform-lookaside.fbsbx.com/platform/profilepic/?eai=Aa4GrcPn_GreVmnksES-ikHy_fWLYbwACaaEnVMxMwYV0XtSBJqPtoqBUH4Z6RNXYEWVqqyuQ6_T&amp;psid=25422133907435439&amp;height=50&amp;width=50&amp;ext=1797389880&amp;hash=Afugk9UPjVZkA-OkTjSoDlf-&quot;,&quot;height&quot;:50}}</a></p>
             */
            public Builder picture(java.util.Map<String, ?> picture) {
                this.picture = picture;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
