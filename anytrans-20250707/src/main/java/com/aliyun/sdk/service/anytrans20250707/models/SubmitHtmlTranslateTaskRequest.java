// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.anytrans20250707.models;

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
 * {@link SubmitHtmlTranslateTaskRequest} extends {@link RequestModel}
 *
 * <p>SubmitHtmlTranslateTaskRequest</p>
 */
public class SubmitHtmlTranslateTaskRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ext")
    private Ext ext;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("format")
    private String format;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("scene")
    private String scene;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sourceLanguage")
    private String sourceLanguage;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("targetLanguage")
    private String targetLanguage;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("text")
    private String text;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private SubmitHtmlTranslateTaskRequest(Builder builder) {
        super(builder);
        this.ext = builder.ext;
        this.format = builder.format;
        this.scene = builder.scene;
        this.sourceLanguage = builder.sourceLanguage;
        this.targetLanguage = builder.targetLanguage;
        this.text = builder.text;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitHtmlTranslateTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ext
     */
    public Ext getExt() {
        return this.ext;
    }

    /**
     * @return format
     */
    public String getFormat() {
        return this.format;
    }

    /**
     * @return scene
     */
    public String getScene() {
        return this.scene;
    }

    /**
     * @return sourceLanguage
     */
    public String getSourceLanguage() {
        return this.sourceLanguage;
    }

    /**
     * @return targetLanguage
     */
    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    /**
     * @return text
     */
    public String getText() {
        return this.text;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<SubmitHtmlTranslateTaskRequest, Builder> {
        private Ext ext; 
        private String format; 
        private String scene; 
        private String sourceLanguage; 
        private String targetLanguage; 
        private String text; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(SubmitHtmlTranslateTaskRequest request) {
            super(request);
            this.ext = request.ext;
            this.format = request.format;
            this.scene = request.scene;
            this.sourceLanguage = request.sourceLanguage;
            this.targetLanguage = request.targetLanguage;
            this.text = request.text;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>Extended parameters to control translation behavior.</p>
         */
        public Builder ext(Ext ext) {
            String extShrink = shrink(ext, "ext", "json");
            this.putBodyParameter("ext", extShrink);
            this.ext = ext;
            return this;
        }

        /**
         * <p>The format of the input text.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        public Builder format(String format) {
            this.putBodyParameter("format", format);
            this.format = format;
            return this;
        }

        /**
         * <p>The translation model.</p>
         * 
         * <strong>example:</strong>
         * <p>mt-turbo</p>
         */
        public Builder scene(String scene) {
            this.putBodyParameter("scene", scene);
            this.scene = scene;
            return this;
        }

        /**
         * <p>The source language.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder sourceLanguage(String sourceLanguage) {
            this.putBodyParameter("sourceLanguage", sourceLanguage);
            this.sourceLanguage = sourceLanguage;
            return this;
        }

        /**
         * <p>The target language.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder targetLanguage(String targetLanguage) {
            this.putBodyParameter("targetLanguage", targetLanguage);
            this.targetLanguage = targetLanguage;
            return this;
        }

        /**
         * <p>The HTML content to be translated.</p>
         * 
         * <strong>example:</strong>
         * <!DOCTYPE html>
         * <html lang="zh-CN">
         * <head>
         *     <meta charset="UTF-8">
         *     <meta name="viewport" content="width=device-width, initial-scale=1.0">
         *     <title>我的第一个网页</title>
         * </head>
         * <body>
         *     <h1>欢迎来到我的网页！</h1>
         *     <p>这是一个简单的 HTML 页面。</p>
         *     <p>学习 HTML 是进入网页开发的第一步。</p>
         *     <a href="https://www.example.com">点击这里访问示例网站</a>
         * </body>
         * </html>
         */
        public Builder text(String text) {
            this.putBodyParameter("text", text);
            this.text = text;
            return this;
        }

        /**
         * <p>The ID of the Model Studio workspace used for this request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>llm-kqtrcpdee4xm29xx</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putBodyParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public SubmitHtmlTranslateTaskRequest build() {
            return new SubmitHtmlTranslateTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link SubmitHtmlTranslateTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitHtmlTranslateTaskRequest</p>
     */
    public static class Config extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("callbackUrl")
        private String callbackUrl;

        @com.aliyun.core.annotation.NameInMap("skipCsiCheck")
        private Boolean skipCsiCheck;

        private Config(Builder builder) {
            this.callbackUrl = builder.callbackUrl;
            this.skipCsiCheck = builder.skipCsiCheck;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Config create() {
            return builder().build();
        }

        /**
         * @return callbackUrl
         */
        public String getCallbackUrl() {
            return this.callbackUrl;
        }

        /**
         * @return skipCsiCheck
         */
        public Boolean getSkipCsiCheck() {
            return this.skipCsiCheck;
        }

        public static final class Builder {
            private String callbackUrl; 
            private Boolean skipCsiCheck; 

            private Builder() {
            } 

            private Builder(Config model) {
                this.callbackUrl = model.callbackUrl;
                this.skipCsiCheck = model.skipCsiCheck;
            } 

            /**
             * <p>The callback URL for receiving translation results.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/callback">https://example.com/callback</a></p>
             */
            public Builder callbackUrl(String callbackUrl) {
                this.callbackUrl = callbackUrl;
                return this;
            }

            /**
             * <p>Specifies whether to skip the Content Moderation check. To skip this check, you must first complete the Content Moderation disablement process before calling the API.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder skipCsiCheck(Boolean skipCsiCheck) {
                this.skipCsiCheck = skipCsiCheck;
                return this;
            }

            public Config build() {
                return new Config(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitHtmlTranslateTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitHtmlTranslateTaskRequest</p>
     */
    public static class Examples extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("src")
        private String src;

        @com.aliyun.core.annotation.NameInMap("tgt")
        private String tgt;

        private Examples(Builder builder) {
            this.src = builder.src;
            this.tgt = builder.tgt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Examples create() {
            return builder().build();
        }

        /**
         * @return src
         */
        public String getSrc() {
            return this.src;
        }

        /**
         * @return tgt
         */
        public String getTgt() {
            return this.tgt;
        }

        public static final class Builder {
            private String src; 
            private String tgt; 

            private Builder() {
            } 

            private Builder(Examples model) {
                this.src = model.src;
                this.tgt = model.tgt;
            } 

            /**
             * <p>The source text in the example.</p>
             * 
             * <strong>example:</strong>
             * <p>你好</p>
             */
            public Builder src(String src) {
                this.src = src;
                return this;
            }

            /**
             * <p>The target text in the example.</p>
             * 
             * <strong>example:</strong>
             * <p>hello</p>
             */
            public Builder tgt(String tgt) {
                this.tgt = tgt;
                return this;
            }

            public Examples build() {
                return new Examples(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitHtmlTranslateTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitHtmlTranslateTaskRequest</p>
     */
    public static class Terminologies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("src")
        private String src;

        @com.aliyun.core.annotation.NameInMap("tgt")
        private String tgt;

        private Terminologies(Builder builder) {
            this.src = builder.src;
            this.tgt = builder.tgt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Terminologies create() {
            return builder().build();
        }

        /**
         * @return src
         */
        public String getSrc() {
            return this.src;
        }

        /**
         * @return tgt
         */
        public String getTgt() {
            return this.tgt;
        }

        public static final class Builder {
            private String src; 
            private String tgt; 

            private Builder() {
            } 

            private Builder(Terminologies model) {
                this.src = model.src;
                this.tgt = model.tgt;
            } 

            /**
             * <p>The source text for the terminology pair.</p>
             * 
             * <strong>example:</strong>
             * <p>机器学习</p>
             */
            public Builder src(String src) {
                this.src = src;
                return this;
            }

            /**
             * <p>The target text for the terminology pair.</p>
             * 
             * <strong>example:</strong>
             * <p>ML</p>
             */
            public Builder tgt(String tgt) {
                this.tgt = tgt;
                return this;
            }

            public Terminologies build() {
                return new Terminologies(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitHtmlTranslateTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitHtmlTranslateTaskRequest</p>
     */
    public static class TextTransform extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("toLower")
        private Boolean toLower;

        @com.aliyun.core.annotation.NameInMap("toTitle")
        private Boolean toTitle;

        @com.aliyun.core.annotation.NameInMap("toUpper")
        private Boolean toUpper;

        private TextTransform(Builder builder) {
            this.toLower = builder.toLower;
            this.toTitle = builder.toTitle;
            this.toUpper = builder.toUpper;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TextTransform create() {
            return builder().build();
        }

        /**
         * @return toLower
         */
        public Boolean getToLower() {
            return this.toLower;
        }

        /**
         * @return toTitle
         */
        public Boolean getToTitle() {
            return this.toTitle;
        }

        /**
         * @return toUpper
         */
        public Boolean getToUpper() {
            return this.toUpper;
        }

        public static final class Builder {
            private Boolean toLower; 
            private Boolean toTitle; 
            private Boolean toUpper; 

            private Builder() {
            } 

            private Builder(TextTransform model) {
                this.toLower = model.toLower;
                this.toTitle = model.toTitle;
                this.toUpper = model.toUpper;
            } 

            /**
             * <p>Converts the entire translated text to lowercase.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder toLower(Boolean toLower) {
                this.toLower = toLower;
                return this;
            }

            /**
             * <p>Converts the translated text to title case.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder toTitle(Boolean toTitle) {
                this.toTitle = toTitle;
                return this;
            }

            /**
             * <p>Converts the entire translated text to uppercase.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder toUpper(Boolean toUpper) {
                this.toUpper = toUpper;
                return this;
            }

            public TextTransform build() {
                return new TextTransform(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitHtmlTranslateTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitHtmlTranslateTaskRequest</p>
     */
    public static class Ext extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("config")
        private Config config;

        @com.aliyun.core.annotation.NameInMap("domainHint")
        private String domainHint;

        @com.aliyun.core.annotation.NameInMap("examples")
        private java.util.List<Examples> examples;

        @com.aliyun.core.annotation.NameInMap("paramMap")
        private Object paramMap;

        @com.aliyun.core.annotation.NameInMap("sensitives")
        private java.util.List<String> sensitives;

        @com.aliyun.core.annotation.NameInMap("terminologies")
        private java.util.List<Terminologies> terminologies;

        @com.aliyun.core.annotation.NameInMap("textTransform")
        private TextTransform textTransform;

        @com.aliyun.core.annotation.NameInMap("trackingData")
        private String trackingData;

        private Ext(Builder builder) {
            this.config = builder.config;
            this.domainHint = builder.domainHint;
            this.examples = builder.examples;
            this.paramMap = builder.paramMap;
            this.sensitives = builder.sensitives;
            this.terminologies = builder.terminologies;
            this.textTransform = builder.textTransform;
            this.trackingData = builder.trackingData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Ext create() {
            return builder().build();
        }

        /**
         * @return config
         */
        public Config getConfig() {
            return this.config;
        }

        /**
         * @return domainHint
         */
        public String getDomainHint() {
            return this.domainHint;
        }

        /**
         * @return examples
         */
        public java.util.List<Examples> getExamples() {
            return this.examples;
        }

        /**
         * @return paramMap
         */
        public Object getParamMap() {
            return this.paramMap;
        }

        /**
         * @return sensitives
         */
        public java.util.List<String> getSensitives() {
            return this.sensitives;
        }

        /**
         * @return terminologies
         */
        public java.util.List<Terminologies> getTerminologies() {
            return this.terminologies;
        }

        /**
         * @return textTransform
         */
        public TextTransform getTextTransform() {
            return this.textTransform;
        }

        /**
         * @return trackingData
         */
        public String getTrackingData() {
            return this.trackingData;
        }

        public static final class Builder {
            private Config config; 
            private String domainHint; 
            private java.util.List<Examples> examples; 
            private Object paramMap; 
            private java.util.List<String> sensitives; 
            private java.util.List<Terminologies> terminologies; 
            private TextTransform textTransform; 
            private String trackingData; 

            private Builder() {
            } 

            private Builder(Ext model) {
                this.config = model.config;
                this.domainHint = model.domainHint;
                this.examples = model.examples;
                this.paramMap = model.paramMap;
                this.sensitives = model.sensitives;
                this.terminologies = model.terminologies;
                this.textTransform = model.textTransform;
                this.trackingData = model.trackingData;
            } 

            /**
             * <p>Provides specific configuration settings for the translation task.</p>
             */
            public Builder config(Config config) {
                this.config = config;
                return this;
            }

            /**
             * <p>A natural language prompt in English to guide the model&quot;s translation style.</p>
             * 
             * <strong>example:</strong>
             * <p>his sentence from an e-commerce product image, please provide a translation that is both highly concise and no more than 1.2 times the length of the original.</p>
             */
            public Builder domainHint(String domainHint) {
                this.domainHint = domainHint;
                return this;
            }

            /**
             * <p>A list of translation examples.</p>
             */
            public Builder examples(java.util.List<Examples> examples) {
                this.examples = examples;
                return this;
            }

            /**
             * <p>Provides extended parameter configuration. The <code>bizUserId</code> key specifies the business user ID to isolate custom terminology enforcement by user. The <code>bizType</code> key specifies the business scenario type to isolate custom terminology enforcement by scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;bizUserld&quot;:&quot;123456&quot;,&quot;bizType&quot;:session&quot;}</p>
             */
            public Builder paramMap(Object paramMap) {
                this.paramMap = paramMap;
                return this;
            }

            /**
             * <p>A list of sensitive words to filter from the translation.</p>
             */
            public Builder sensitives(java.util.List<String> sensitives) {
                this.sensitives = sensitives;
                return this;
            }

            /**
             * <p>A list of custom terminology pairs to apply to the translation.</p>
             */
            public Builder terminologies(java.util.List<Terminologies> terminologies) {
                this.terminologies = terminologies;
                return this;
            }

            /**
             * <p>Specifies case transformations for the translated text.</p>
             */
            public Builder textTransform(TextTransform textTransform) {
                this.textTransform = textTransform;
                return this;
            }

            /**
             * <p>Custom passthrough data that the service returns unprocessed in the response. Useful for tasks such as event tracking.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;traceId&quot;:&quot;trace_123456&quot;}</p>
             */
            public Builder trackingData(String trackingData) {
                this.trackingData = trackingData;
                return this;
            }

            public Ext build() {
                return new Ext(this);
            } 

        } 

    }
}
