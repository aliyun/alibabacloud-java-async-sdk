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
 * {@link SubmitDocTranslateTaskRequest} extends {@link RequestModel}
 *
 * <p>SubmitDocTranslateTaskRequest</p>
 */
public class SubmitDocTranslateTaskRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ext")
    private Ext ext;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("format")
    private String format;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("scene")
    @com.aliyun.core.annotation.Validation(required = true)
    private String scene;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sourceLanguage")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceLanguage;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("targetLanguage")
    private String targetLanguage;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("text")
    @com.aliyun.core.annotation.Validation(required = true)
    private String text;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private SubmitDocTranslateTaskRequest(Builder builder) {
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

    public static SubmitDocTranslateTaskRequest create() {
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

    public static final class Builder extends Request.Builder<SubmitDocTranslateTaskRequest, Builder> {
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

        private Builder(SubmitDocTranslateTaskRequest request) {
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
         * <p>The extended parameters that control the translation feature.</p>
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
         * <p>This parameter is required.</p>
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
         * <p>The URL of the file to be translated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://xxx-hangzhou.aliyuncs.com/docs/tmp/%E6%A0%B7%E4%BE%8B_%E6%97%A0%E5%9B%BE.pdf">https://xxx-hangzhou.aliyuncs.com/docs/tmp/%E6%A0%B7%E4%BE%8B_%E6%97%A0%E5%9B%BE.pdf</a></p>
         */
        public Builder text(String text) {
            this.putBodyParameter("text", text);
            this.text = text;
            return this;
        }

        /**
         * <p>The ID of the Model Studio workspace used for the current request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>llm-kqtrcpdee4xm29xc</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putBodyParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public SubmitDocTranslateTaskRequest build() {
            return new SubmitDocTranslateTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link SubmitDocTranslateTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitDocTranslateTaskRequest</p>
     */
    public static class Config extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("isBilingual")
        private Boolean isBilingual;

        @com.aliyun.core.annotation.NameInMap("skipImgTrans")
        private Boolean skipImgTrans;

        private Config(Builder builder) {
            this.isBilingual = builder.isBilingual;
            this.skipImgTrans = builder.skipImgTrans;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Config create() {
            return builder().build();
        }

        /**
         * @return isBilingual
         */
        public Boolean getIsBilingual() {
            return this.isBilingual;
        }

        /**
         * @return skipImgTrans
         */
        public Boolean getSkipImgTrans() {
            return this.skipImgTrans;
        }

        public static final class Builder {
            private Boolean isBilingual; 
            private Boolean skipImgTrans; 

            private Builder() {
            } 

            private Builder(Config model) {
                this.isBilingual = model.isBilingual;
                this.skipImgTrans = model.skipImgTrans;
            } 

            /**
             * <p>Specifies whether to display the document translation results bilingually.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isBilingual(Boolean isBilingual) {
                this.isBilingual = isBilingual;
                return this;
            }

            /**
             * <p>Specifies whether to translate images in the PDF document.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder skipImgTrans(Boolean skipImgTrans) {
                this.skipImgTrans = skipImgTrans;
                return this;
            }

            public Config build() {
                return new Config(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitDocTranslateTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitDocTranslateTaskRequest</p>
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
             * <p>Machine learning</p>
             */
            public Builder src(String src) {
                this.src = src;
                return this;
            }

            /**
             * <p>The translated text after intervention.</p>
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
     * {@link SubmitDocTranslateTaskRequest} extends {@link TeaModel}
     *
     * <p>SubmitDocTranslateTaskRequest</p>
     */
    public static class Ext extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("config")
        private Config config;

        @com.aliyun.core.annotation.NameInMap("domainHint")
        private String domainHint;

        @com.aliyun.core.annotation.NameInMap("paramMap")
        private Object paramMap;

        @com.aliyun.core.annotation.NameInMap("terminologies")
        private java.util.List<Terminologies> terminologies;

        @com.aliyun.core.annotation.NameInMap("trackingData")
        private String trackingData;

        private Ext(Builder builder) {
            this.config = builder.config;
            this.domainHint = builder.domainHint;
            this.paramMap = builder.paramMap;
            this.terminologies = builder.terminologies;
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
         * @return paramMap
         */
        public Object getParamMap() {
            return this.paramMap;
        }

        /**
         * @return terminologies
         */
        public java.util.List<Terminologies> getTerminologies() {
            return this.terminologies;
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
            private Object paramMap; 
            private java.util.List<Terminologies> terminologies; 
            private String trackingData; 

            private Builder() {
            } 

            private Builder(Ext model) {
                this.config = model.config;
                this.domainHint = model.domainHint;
                this.paramMap = model.paramMap;
                this.terminologies = model.terminologies;
                this.trackingData = model.trackingData;
            } 

            /**
             * <p>The translation behavior configuration.</p>
             */
            public Builder config(Config config) {
                this.config = config;
                return this;
            }

            /**
             * <p>The domain style prompt, which makes the translation conform to the expression characteristics of a specific domain.</p>
             * 
             * <strong>example:</strong>
             * <p>This text comes from a rigorous academic paper. Please provide a translation that complies with academic standards.</p>
             */
            public Builder domainHint(String domainHint) {
                this.domainHint = domainHint;
                return this;
            }

            /**
             * <p>The extension parameter settings (bizUserId: the user ID at the business level, used to distinguish different business users and implement user-isolated glossary intervention without mutual interference. bizType: the business scenario type or identity, used to distinguish different scenarios and implement scenario-isolated glossary intervention without mutual interference).</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;bizUserld&quot;:&quot;123456&quot;,&quot;bizType&quot;:session&quot;}</p>
             */
            public Builder paramMap(Object paramMap) {
                this.paramMap = paramMap;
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
             * <p>The custom pass-through data defined by the user. The translation service does not process the data and returns it as is. This is used for scenarios such as instrumentation.</p>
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
