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
 * {@link BatchTranslateRequest} extends {@link RequestModel}
 *
 * <p>BatchTranslateRequest</p>
 */
public class BatchTranslateRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("appName")
    private String appName;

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
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceLanguage;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("targetLanguage")
    @com.aliyun.core.annotation.Validation(required = true)
    private String targetLanguage;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("text")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> text;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private BatchTranslateRequest(Builder builder) {
        super(builder);
        this.appName = builder.appName;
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

    public static BatchTranslateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appName
     */
    public String getAppName() {
        return this.appName;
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
    public java.util.Map<String, ?> getText() {
        return this.text;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<BatchTranslateRequest, Builder> {
        private String appName; 
        private Ext ext; 
        private String format; 
        private String scene; 
        private String sourceLanguage; 
        private String targetLanguage; 
        private java.util.Map<String, ?> text; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(BatchTranslateRequest request) {
            super(request);
            this.appName = request.appName;
            this.ext = request.ext;
            this.format = request.format;
            this.scene = request.scene;
            this.sourceLanguage = request.sourceLanguage;
            this.targetLanguage = request.targetLanguage;
            this.text = request.text;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The call source.</p>
         * 
         * <strong>example:</strong>
         * <p>baidufanyi</p>
         */
        public Builder appName(String appName) {
            this.putBodyParameter("appName", appName);
            this.appName = appName;
            return this;
        }

        /**
         * <p>The extended parameters used to control the translation feature.</p>
         */
        public Builder ext(Ext ext) {
            String extShrink = shrink(ext, "ext", "json");
            this.putBodyParameter("ext", extShrink);
            this.ext = ext;
            return this;
        }

        /**
         * <p>The translation format.</p>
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
         * <p>mt-flash</p>
         */
        public Builder scene(String scene) {
            this.putBodyParameter("scene", scene);
            this.scene = scene;
            return this;
        }

        /**
         * <p>The source language.</p>
         * <p>This parameter is required.</p>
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
         * <p>This parameter is required.</p>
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
         * <p>The text to be translated in batches.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;0&quot;:&quot;How is the weather tomorrow?&quot;,&quot;1&quot;:&quot;Did you have lunch?&quot;}</p>
         */
        public Builder text(java.util.Map<String, ?> text) {
            String textShrink = shrink(text, "text", "json");
            this.putBodyParameter("text", textShrink);
            this.text = text;
            return this;
        }

        /**
         * <p>The ID of the Model Studio workspace used for the current request.</p>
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
        public BatchTranslateRequest build() {
            return new BatchTranslateRequest(this);
        } 

    } 

    /**
     * 
     * {@link BatchTranslateRequest} extends {@link TeaModel}
     *
     * <p>BatchTranslateRequest</p>
     */
    public static class Config extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("skipCsiCheck")
        private Boolean skipCsiCheck;

        private Config(Builder builder) {
            this.skipCsiCheck = builder.skipCsiCheck;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Config create() {
            return builder().build();
        }

        /**
         * @return skipCsiCheck
         */
        public Boolean getSkipCsiCheck() {
            return this.skipCsiCheck;
        }

        public static final class Builder {
            private Boolean skipCsiCheck; 

            private Builder() {
            } 

            private Builder(Config model) {
                this.skipCsiCheck = model.skipCsiCheck;
            } 

            /**
             * <p>Specifies whether to skip the Content Moderation check. To skip the check, you must complete the process of disabling Content Moderation before making the call.</p>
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
     * {@link BatchTranslateRequest} extends {@link TeaModel}
     *
     * <p>BatchTranslateRequest</p>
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
             * <p>The source text.</p>
             * 
             * <strong>example:</strong>
             * <p>Hello</p>
             */
            public Builder src(String src) {
                this.src = src;
                return this;
            }

            /**
             * <p>The target text.</p>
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
     * {@link BatchTranslateRequest} extends {@link TeaModel}
     *
     * <p>BatchTranslateRequest</p>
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
             * <p>The source text.</p>
             * 
             * <strong>example:</strong>
             * <p>Application interface</p>
             */
            public Builder src(String src) {
                this.src = src;
                return this;
            }

            /**
             * <p>The target text after intervention.</p>
             * 
             * <strong>example:</strong>
             * <p>API</p>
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
     * {@link BatchTranslateRequest} extends {@link TeaModel}
     *
     * <p>BatchTranslateRequest</p>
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
             * <p>Specifies whether to convert all translated text to lowercase.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder toLower(Boolean toLower) {
                this.toLower = toLower;
                return this;
            }

            /**
             * <p>Specifies whether to convert the translated text to title case.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder toTitle(Boolean toTitle) {
                this.toTitle = toTitle;
                return this;
            }

            /**
             * <p>Specifies whether to convert all translated text to uppercase.</p>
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
     * {@link BatchTranslateRequest} extends {@link TeaModel}
     *
     * <p>BatchTranslateRequest</p>
     */
    public static class Ext extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("config")
        private Config config;

        @com.aliyun.core.annotation.NameInMap("domainHint")
        private String domainHint;

        @com.aliyun.core.annotation.NameInMap("examples")
        private java.util.List<Examples> examples;

        @com.aliyun.core.annotation.NameInMap("langDetect")
        private Boolean langDetect;

        @com.aliyun.core.annotation.NameInMap("paramMap")
        private Object paramMap;

        @com.aliyun.core.annotation.NameInMap("sensitives")
        private java.util.List<String> sensitives;

        @com.aliyun.core.annotation.NameInMap("terminologies")
        private java.util.List<Terminologies> terminologies;

        @com.aliyun.core.annotation.NameInMap("textTransform")
        private TextTransform textTransform;

        private Ext(Builder builder) {
            this.config = builder.config;
            this.domainHint = builder.domainHint;
            this.examples = builder.examples;
            this.langDetect = builder.langDetect;
            this.paramMap = builder.paramMap;
            this.sensitives = builder.sensitives;
            this.terminologies = builder.terminologies;
            this.textTransform = builder.textTransform;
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
         * @return langDetect
         */
        public Boolean getLangDetect() {
            return this.langDetect;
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

        public static final class Builder {
            private Config config; 
            private String domainHint; 
            private java.util.List<Examples> examples; 
            private Boolean langDetect; 
            private Object paramMap; 
            private java.util.List<String> sensitives; 
            private java.util.List<Terminologies> terminologies; 
            private TextTransform textTransform; 

            private Builder() {
            } 

            private Builder(Ext model) {
                this.config = model.config;
                this.domainHint = model.domainHint;
                this.examples = model.examples;
                this.langDetect = model.langDetect;
                this.paramMap = model.paramMap;
                this.sensitives = model.sensitives;
                this.terminologies = model.terminologies;
                this.textTransform = model.textTransform;
            } 

            /**
             * <p>The configurations used to control translation behavior.</p>
             */
            public Builder config(Config config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The domain hint, which is a natural language text in English used to specify the translation style of the large language model.</p>
             * 
             * <strong>example:</strong>
             * <p>this sentence from an e-commerce product image, please provide a translation that is both highly concise and no more than 1.2 times the length of the original.</p>
             */
            public Builder domainHint(String domainHint) {
                this.domainHint = domainHint;
                return this;
            }

            /**
             * <p>The list of translation examples.</p>
             */
            public Builder examples(java.util.List<Examples> examples) {
                this.examples = examples;
                return this;
            }

            /**
             * <p>Specifies whether to enable automatic detection of the source language. If this parameter is set to true, the sourceLanguage parameter does not take effect.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder langDetect(Boolean langDetect) {
                this.langDetect = langDetect;
                return this;
            }

            /**
             * <p>The extension parameter settings. bizUserId: the user ID at the business level, used to distinguish different business users and achieve user-isolated glossary intervention without mutual interference. bizType: the business scenario type or identity, used to distinguish different scenarios and achieve scenario-isolated glossary intervention without mutual interference.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;bizUserld&quot;:&quot;123456&quot;,&quot;bizType&quot;:session&quot;}</p>
             */
            public Builder paramMap(Object paramMap) {
                this.paramMap = paramMap;
                return this;
            }

            /**
             * <p>The sensitive word library.</p>
             */
            public Builder sensitives(java.util.List<String> sensitives) {
                this.sensitives = sensitives;
                return this;
            }

            /**
             * <p>The translation terminology library.</p>
             */
            public Builder terminologies(java.util.List<Terminologies> terminologies) {
                this.terminologies = terminologies;
                return this;
            }

            /**
             * <p>The text transformation applied to the translated text.</p>
             */
            public Builder textTransform(TextTransform textTransform) {
                this.textTransform = textTransform;
                return this;
            }

            public Ext build() {
                return new Ext(this);
            } 

        } 

    }
}
