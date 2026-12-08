// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sophonsoar20220728.models;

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
 * {@link DescribePopApiResponseBody} extends {@link TeaModel}
 *
 * <p>DescribePopApiResponseBody</p>
 */
public class DescribePopApiResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ApiName")
    private String apiName;

    @com.aliyun.core.annotation.NameInMap("OpenApiMetaList")
    private java.util.List<OpenApiMetaList> openApiMetaList;

    @com.aliyun.core.annotation.NameInMap("PopCode")
    private String popCode;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Version")
    private String version;

    private DescribePopApiResponseBody(Builder builder) {
        this.apiName = builder.apiName;
        this.openApiMetaList = builder.openApiMetaList;
        this.popCode = builder.popCode;
        this.requestId = builder.requestId;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribePopApiResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return apiName
     */
    public String getApiName() {
        return this.apiName;
    }

    /**
     * @return openApiMetaList
     */
    public java.util.List<OpenApiMetaList> getOpenApiMetaList() {
        return this.openApiMetaList;
    }

    /**
     * @return popCode
     */
    public String getPopCode() {
        return this.popCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return version
     */
    public String getVersion() {
        return this.version;
    }

    public static final class Builder {
        private String apiName; 
        private java.util.List<OpenApiMetaList> openApiMetaList; 
        private String popCode; 
        private String requestId; 
        private String version; 

        private Builder() {
        } 

        private Builder(DescribePopApiResponseBody model) {
            this.apiName = model.apiName;
            this.openApiMetaList = model.openApiMetaList;
            this.popCode = model.popCode;
            this.requestId = model.requestId;
            this.version = model.version;
        } 

        /**
         * <p>The name of the API.</p>
         * 
         * <strong>example:</strong>
         * <p>AddAssetCleanConfig</p>
         */
        public Builder apiName(String apiName) {
            this.apiName = apiName;
            return this;
        }

        /**
         * <p>List of API information.</p>
         */
        public Builder openApiMetaList(java.util.List<OpenApiMetaList> openApiMetaList) {
            this.openApiMetaList = openApiMetaList;
            return this;
        }

        /**
         * <p>The POP code of the Alibaba Cloud product API.</p>
         * 
         * <strong>example:</strong>
         * <p>Sas</p>
         */
        public Builder popCode(String popCode) {
            this.popCode = popCode;
            return this;
        }

        /**
         * <p>The ID of the request. Alibaba Cloud generates this unique ID for each request. Use this ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>1A01B0BA-<strong><strong>-5813-</strong></strong>-A5DA15FA95AE</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The version number of the API.</p>
         * 
         * <strong>example:</strong>
         * <p>2019-09-10</p>
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        public DescribePopApiResponseBody build() {
            return new DescribePopApiResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribePopApiResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePopApiResponseBody</p>
     */
    public static class OpenApiMetaList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("ExampleValue")
        private String exampleValue;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Required")
        private Boolean required;

        @com.aliyun.core.annotation.NameInMap("Style")
        private String style;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private OpenApiMetaList(Builder builder) {
            this.description = builder.description;
            this.exampleValue = builder.exampleValue;
            this.name = builder.name;
            this.required = builder.required;
            this.style = builder.style;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OpenApiMetaList create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return exampleValue
         */
        public String getExampleValue() {
            return this.exampleValue;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return required
         */
        public Boolean getRequired() {
            return this.required;
        }

        /**
         * @return style
         */
        public String getStyle() {
            return this.style;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String description; 
            private String exampleValue; 
            private String name; 
            private Boolean required; 
            private String style; 
            private String type; 

            private Builder() {
            } 

            private Builder(OpenApiMetaList model) {
                this.description = model.description;
                this.exampleValue = model.exampleValue;
                this.name = model.name;
                this.required = model.required;
                this.style = model.style;
                this.type = model.type;
            } 

            /**
             * <p>The description of the parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>demo parameter</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The example value.</p>
             * 
             * <strong>example:</strong>
             * <p>12.xx.xx.xx</p>
             */
            public Builder exampleValue(String exampleValue) {
                this.exampleValue = exampleValue;
                return this;
            }

            /**
             * <p>The parameter name.</p>
             * 
             * <strong>example:</strong>
             * <p>DescribePopApi</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Indicates whether the parameter is required.</p>
             * <ul>
             * <li><p><strong>true</strong>: required.</p>
             * </li>
             * <li><p><strong>false</strong>: not required.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder required(Boolean required) {
                this.required = required;
                return this;
            }

            /**
             * <p>The serialization method for an array parameter. Valid values:</p>
             * <ul>
             * <li><p><strong>repeatList</strong>: An array is serialized in the XXX.N format. Example: Instance.1=i-instance1&amp;&amp;Instance.2=i-instance2.</p>
             * </li>
             * <li><p><strong>simple</strong>: An array is serialized as a comma-separated string. Example: i-instance1,i-instance2.</p>
             * </li>
             * <li><p><strong>spaceDelimited</strong>: An array is serialized as a space-separated string. Example: i-instance1 i-instance2.</p>
             * </li>
             * <li><p><strong>pipeDelimited</strong>: An array is serialized as a pipe-separated string. Example: i-instance1|i-instance2.</p>
             * </li>
             * <li><p><strong>json</strong>: An array is serialized in JSON format. Example: [&quot;i-instance1&quot;,&quot;i-instance2&quot;].</p>
             * </li>
             * <li><p><strong>flat</strong>: An array is serialized in the XXX.N format. Example: Instance.1=i-instance1&amp;Instance.2=i-instance2.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>json</p>
             */
            public Builder style(String style) {
                this.style = style;
                return this;
            }

            /**
             * <p>The data type of the parameter. Valid values:</p>
             * <ul>
             * <li><p><strong>string</strong>: a string.</p>
             * </li>
             * <li><p><strong>boolean</strong>: a Boolean value.</p>
             * </li>
             * <li><p><strong>integer</strong>: an integer.</p>
             * </li>
             * <li><p><strong>long</strong>: a long integer.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>string</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public OpenApiMetaList build() {
                return new OpenApiMetaList(this);
            } 

        } 

    }
}
