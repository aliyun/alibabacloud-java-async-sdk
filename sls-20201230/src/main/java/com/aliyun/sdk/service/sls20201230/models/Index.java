// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link Index} extends {@link TeaModel}
 *
 * <p>Index</p>
 */
public class Index extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("keys")
    private java.util.Map<String, IndexKey> keys;

    @com.aliyun.core.annotation.NameInMap("line")
    private Line line;

    @com.aliyun.core.annotation.NameInMap("log_reduce")
    private Boolean logReduce;

    @com.aliyun.core.annotation.NameInMap("log_reduce_black_list")
    private java.util.List<String> logReduceBlackList;

    @com.aliyun.core.annotation.NameInMap("log_reduce_white_list")
    private java.util.List<String> logReduceWhiteList;

    @com.aliyun.core.annotation.NameInMap("max_text_len")
    private Integer maxTextLen;

    @com.aliyun.core.annotation.NameInMap("scan_index")
    private Boolean scanIndex;

    private Index(Builder builder) {
        this.keys = builder.keys;
        this.line = builder.line;
        this.logReduce = builder.logReduce;
        this.logReduceBlackList = builder.logReduceBlackList;
        this.logReduceWhiteList = builder.logReduceWhiteList;
        this.maxTextLen = builder.maxTextLen;
        this.scanIndex = builder.scanIndex;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Index create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return keys
     */
    public java.util.Map<String, IndexKey> getKeys() {
        return this.keys;
    }

    /**
     * @return line
     */
    public Line getLine() {
        return this.line;
    }

    /**
     * @return logReduce
     */
    public Boolean getLogReduce() {
        return this.logReduce;
    }

    /**
     * @return logReduceBlackList
     */
    public java.util.List<String> getLogReduceBlackList() {
        return this.logReduceBlackList;
    }

    /**
     * @return logReduceWhiteList
     */
    public java.util.List<String> getLogReduceWhiteList() {
        return this.logReduceWhiteList;
    }

    /**
     * @return maxTextLen
     */
    public Integer getMaxTextLen() {
        return this.maxTextLen;
    }

    /**
     * @return scanIndex
     */
    public Boolean getScanIndex() {
        return this.scanIndex;
    }

    public static final class Builder {
        private java.util.Map<String, IndexKey> keys; 
        private Line line; 
        private Boolean logReduce; 
        private java.util.List<String> logReduceBlackList; 
        private java.util.List<String> logReduceWhiteList; 
        private Integer maxTextLen; 
        private Boolean scanIndex; 

        private Builder() {
        } 

        private Builder(Index model) {
            this.keys = model.keys;
            this.line = model.line;
            this.logReduce = model.logReduce;
            this.logReduceBlackList = model.logReduceBlackList;
            this.logReduceWhiteList = model.logReduceWhiteList;
            this.maxTextLen = model.maxTextLen;
            this.scanIndex = model.scanIndex;
        } 

        /**
         * <p>The field index configuration. The key is the field name, and the value is the field index configuration. At least one of the full-text index, field index, or scan index must be specified. Field index example:</p>
         * <pre><code>{
         *     &quot;region&quot;: {
         *       &quot;doc_value&quot;: true,
         *       &quot;alias&quot;: &quot;&quot;,
         *       &quot;type&quot;: &quot;text&quot;,
         *       &quot;caseSensitive&quot;: false,
         *       &quot;chn&quot;: false,
         *       &quot;token&quot;: [&quot;,&quot;,&quot; &quot;,&quot;\&quot;&quot;,&quot;\&quot;&quot;,&quot;;&quot;,&quot;=&quot;,&quot;(&quot;,&quot;)&quot;,&quot;[&quot;,&quot;]&quot;,&quot;{&quot;,&quot;}&quot;,&quot;?&quot;,&quot;@&quot;,&quot;&lt;&quot;,&quot;&amp;&quot;,&quot;/&quot;,&quot;:&quot;,&quot;\n&quot;,&quot;\t&quot;,&quot;\r&quot;]
         *     },
         *     &quot;end_time&quot;: {
         *       &quot;doc_value&quot;: true,
         *       &quot;alias&quot;: &quot;&quot;,
         *       &quot;type&quot;: &quot;long&quot;
         *     },
         *     &quot;request_time&quot;: {
         *       &quot;doc_value&quot;: true,
         *       &quot;alias&quot;: &quot;&quot;,
         *       &quot;type&quot;: &quot;double&quot;
         *     }
         *   }
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;region&quot;: {
         *       &quot;doc_value&quot;: true,
         *       &quot;alias&quot;: &quot;&quot;,
         *       &quot;type&quot;: &quot;text&quot;,
         *       &quot;caseSensitive&quot;: false,
         *       &quot;chn&quot;: false,
         *       &quot;token&quot;: [&quot;,&quot;,&quot; &quot;,&quot;&quot;&quot;,&quot;&quot;&quot;,&quot;;&quot;,&quot;=&quot;,&quot;(&quot;,&quot;)&quot;,&quot;[&quot;,&quot;]&quot;,&quot;{&quot;,&quot;}&quot;,&quot;?&quot;,&quot;@&quot;,&quot;&lt;&quot;,&quot;&amp;&quot;,&quot;/&quot;,&quot;:&quot;,&quot;\n&quot;,&quot;\t&quot;,&quot;\r&quot;]
         *     },
         *     &quot;end_time&quot;: {
         *       &quot;doc_value&quot;: true,
         *       &quot;alias&quot;: &quot;&quot;,
         *       &quot;type&quot;: &quot;long&quot;
         *     },
         *     &quot;request_time&quot;: {
         *       &quot;doc_value&quot;: true,
         *       &quot;alias&quot;: &quot;&quot;,
         *       &quot;type&quot;: &quot;double&quot;
         *     }
         *   }</p>
         */
        public Builder keys(java.util.Map<String, IndexKey> keys) {
            this.keys = keys;
            return this;
        }

        /**
         * <p>The full-text index configuration. At least one of the full-text index, field index, or scan index must be specified. Full-text index example:</p>
         * <pre><code>{
         *     &quot;chn&quot;: false,
         *     &quot;caseSensitive&quot;: false,
         *     &quot;token&quot;:[&quot;,&quot;,&quot; &quot;,&quot;\&quot;&quot;,&quot;\&quot;&quot;,&quot;;&quot;,&quot;=&quot;,&quot;(&quot;,&quot;)&quot;,&quot;[&quot;,&quot;]&quot;,&quot;{&quot;,&quot;}&quot;,&quot;?&quot;,&quot;@&quot;,&quot;&lt;&quot;,&quot;&amp;&quot;,&quot;/&quot;,&quot;:&quot;,&quot;\n&quot;,&quot;\t&quot;,&quot;\r&quot;]
         * }
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;chn&quot;: false,
         *     &quot;caseSensitive&quot;: false,
         *     &quot;token&quot;:[&quot;,&quot;,&quot; &quot;,&quot;&quot;&quot;,&quot;&quot;&quot;,&quot;;&quot;,&quot;=&quot;,&quot;(&quot;,&quot;)&quot;,&quot;[&quot;,&quot;]&quot;,&quot;{&quot;,&quot;}&quot;,&quot;?&quot;,&quot;@&quot;,&quot;&lt;&quot;,&quot;&amp;&quot;,&quot;/&quot;,&quot;:&quot;,&quot;\n&quot;,&quot;\t&quot;,&quot;\r&quot;]
         * }</p>
         */
        public Builder line(Line line) {
            this.line = line;
            return this;
        }

        /**
         * <p>Specifies whether to enable LogReduce. After this feature is enabled, at most one of the whitelist and blacklist takes effect. Valid values:</p>
         * <ul>
         * <li>true: enables LogReduce.</li>
         * <li>false: disables LogReduce. This is the default value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder logReduce(Boolean logReduce) {
            this.logReduce = logReduce;
            return this;
        }

        /**
         * <p>The blacklist for filtering LogReduce fields. This parameter takes effect only when LogReduce is enabled.</p>
         */
        public Builder logReduceBlackList(java.util.List<String> logReduceBlackList) {
            this.logReduceBlackList = logReduceBlackList;
            return this;
        }

        /**
         * <p>The whitelist for filtering LogReduce fields. This parameter takes effect only when LogReduce is enabled.</p>
         */
        public Builder logReduceWhiteList(java.util.List<String> logReduceWhiteList) {
            this.logReduceWhiteList = logReduceWhiteList;
            return this;
        }

        /**
         * <p>By default, the maximum length of a field value in Simple Log Service is 2,048 bytes (2 KB). To modify the maximum length of a field value, you can set the maximum length of a text field for analytics. Valid values: 64 to 16384. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>2048</p>
         */
        public Builder maxTextLen(Integer maxTextLen) {
            this.maxTextLen = maxTextLen;
            return this;
        }

        /**
         * <p>Specifies whether to enable the scan index. At least one of the full-text index, field index, or scan index must be specified.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder scanIndex(Boolean scanIndex) {
            this.scanIndex = scanIndex;
            return this;
        }

        public Index build() {
            return new Index(this);
        } 

    } 

    /**
     * 
     * {@link Index} extends {@link TeaModel}
     *
     * <p>Index</p>
     */
    public static class Line extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("auto_key_detect")
        private Boolean autoKeyDetect;

        @com.aliyun.core.annotation.NameInMap("auto_text_keys")
        private java.util.List<String> autoTextKeys;

        @com.aliyun.core.annotation.NameInMap("caseSensitive")
        private Boolean caseSensitive;

        @com.aliyun.core.annotation.NameInMap("chn")
        private Boolean chn;

        @com.aliyun.core.annotation.NameInMap("exclude_keys")
        private java.util.List<String> excludeKeys;

        @com.aliyun.core.annotation.NameInMap("include_keys")
        private java.util.List<String> includeKeys;

        @com.aliyun.core.annotation.NameInMap("token")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> token;

        private Line(Builder builder) {
            this.autoKeyDetect = builder.autoKeyDetect;
            this.autoTextKeys = builder.autoTextKeys;
            this.caseSensitive = builder.caseSensitive;
            this.chn = builder.chn;
            this.excludeKeys = builder.excludeKeys;
            this.includeKeys = builder.includeKeys;
            this.token = builder.token;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Line create() {
            return builder().build();
        }

        /**
         * @return autoKeyDetect
         */
        public Boolean getAutoKeyDetect() {
            return this.autoKeyDetect;
        }

        /**
         * @return autoTextKeys
         */
        public java.util.List<String> getAutoTextKeys() {
            return this.autoTextKeys;
        }

        /**
         * @return caseSensitive
         */
        public Boolean getCaseSensitive() {
            return this.caseSensitive;
        }

        /**
         * @return chn
         */
        public Boolean getChn() {
            return this.chn;
        }

        /**
         * @return excludeKeys
         */
        public java.util.List<String> getExcludeKeys() {
            return this.excludeKeys;
        }

        /**
         * @return includeKeys
         */
        public java.util.List<String> getIncludeKeys() {
            return this.includeKeys;
        }

        /**
         * @return token
         */
        public java.util.List<String> getToken() {
            return this.token;
        }

        public static final class Builder {
            private Boolean autoKeyDetect; 
            private java.util.List<String> autoTextKeys; 
            private Boolean caseSensitive; 
            private Boolean chn; 
            private java.util.List<String> excludeKeys; 
            private java.util.List<String> includeKeys; 
            private java.util.List<String> token; 

            private Builder() {
            } 

            private Builder(Line model) {
                this.autoKeyDetect = model.autoKeyDetect;
                this.autoTextKeys = model.autoTextKeys;
                this.caseSensitive = model.caseSensitive;
                this.chn = model.chn;
                this.excludeKeys = model.excludeKeys;
                this.includeKeys = model.includeKeys;
                this.token = model.token;
            } 

            /**
             * <p>Specifies whether to enable automatic index discovery. After this feature is enabled, fields without indexes in logs are automatically discovered and added to auto_text_keys (automatically discovered indexed fields). The automatically discovered indexed fields are of the text type, have the statistical analysis feature enabled, and inherit the case sensitivity and token configurations from the full-text index.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder autoKeyDetect(Boolean autoKeyDetect) {
                this.autoKeyDetect = autoKeyDetect;
                return this;
            }

            /**
             * <p>The automatically discovered indexed fields. The automatically discovered indexed fields are of the text type, have the statistical analysis feature enabled, and inherit the case sensitivity and token configurations from the full-text index. After automatic index discovery is disabled, the previously discovered indexes are retained unless this field is explicitly cleared.</p>
             */
            public Builder autoTextKeys(java.util.List<String> autoTextKeys) {
                this.autoTextKeys = autoTextKeys;
                return this;
            }

            /**
             * <p>Specifies whether the index is case-sensitive. Default value: false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder caseSensitive(Boolean caseSensitive) {
                this.caseSensitive = caseSensitive;
                return this;
            }

            /**
             * <p>Specifies whether logs contain Chinese characters. Default value: false. After this feature is enabled, the write performance may decrease.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder chn(Boolean chn) {
                this.chn = chn;
                return this;
            }

            /**
             * <p>The list of excluded fields. This parameter cannot be specified at the same time as include_keys.</p>
             */
            public Builder excludeKeys(java.util.List<String> excludeKeys) {
                this.excludeKeys = excludeKeys;
                return this;
            }

            /**
             * <p>The list of included fields. This parameter cannot be specified at the same time as exclude_keys.</p>
             */
            public Builder includeKeys(java.util.List<String> includeKeys) {
                this.includeKeys = includeKeys;
                return this;
            }

            /**
             * <p>The list of tokens. You can configure a token to specify the tokenization method for the field.</p>
             * <p>This parameter is required.</p>
             */
            public Builder token(java.util.List<String> token) {
                this.token = token;
                return this;
            }

            public Line build() {
                return new Line(this);
            } 

        } 

    }
}
