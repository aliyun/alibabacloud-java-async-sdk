// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bailian20231229.models;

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
 * {@link SubmitIndexAddDocumentsJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitIndexAddDocumentsJobRequest</p>
 */
public class SubmitIndexAddDocumentsJobRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CategoryIds")
    private java.util.List<String> categoryIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChunkMode")
    private String chunkMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChunkSize")
    private Integer chunkSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DocumentIds")
    private java.util.List<String> documentIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableHeaders")
    private Boolean enableHeaders;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Extra")
    private Extra extra;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IndexId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String indexId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OverlapSize")
    private Integer overlapSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Separator")
    private String separator;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceType;

    private SubmitIndexAddDocumentsJobRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.categoryIds = builder.categoryIds;
        this.chunkMode = builder.chunkMode;
        this.chunkSize = builder.chunkSize;
        this.documentIds = builder.documentIds;
        this.enableHeaders = builder.enableHeaders;
        this.extra = builder.extra;
        this.indexId = builder.indexId;
        this.overlapSize = builder.overlapSize;
        this.separator = builder.separator;
        this.sourceType = builder.sourceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitIndexAddDocumentsJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return categoryIds
     */
    public java.util.List<String> getCategoryIds() {
        return this.categoryIds;
    }

    /**
     * @return chunkMode
     */
    public String getChunkMode() {
        return this.chunkMode;
    }

    /**
     * @return chunkSize
     */
    public Integer getChunkSize() {
        return this.chunkSize;
    }

    /**
     * @return documentIds
     */
    public java.util.List<String> getDocumentIds() {
        return this.documentIds;
    }

    /**
     * @return enableHeaders
     */
    public Boolean getEnableHeaders() {
        return this.enableHeaders;
    }

    /**
     * @return extra
     */
    public Extra getExtra() {
        return this.extra;
    }

    /**
     * @return indexId
     */
    public String getIndexId() {
        return this.indexId;
    }

    /**
     * @return overlapSize
     */
    public Integer getOverlapSize() {
        return this.overlapSize;
    }

    /**
     * @return separator
     */
    public String getSeparator() {
        return this.separator;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    public static final class Builder extends Request.Builder<SubmitIndexAddDocumentsJobRequest, Builder> {
        private String workspaceId; 
        private java.util.List<String> categoryIds; 
        private String chunkMode; 
        private Integer chunkSize; 
        private java.util.List<String> documentIds; 
        private Boolean enableHeaders; 
        private Extra extra; 
        private String indexId; 
        private Integer overlapSize; 
        private String separator; 
        private String sourceType; 

        private Builder() {
            super();
        } 

        private Builder(SubmitIndexAddDocumentsJobRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.categoryIds = request.categoryIds;
            this.chunkMode = request.chunkMode;
            this.chunkSize = request.chunkSize;
            this.documentIds = request.documentIds;
            this.enableHeaders = request.enableHeaders;
            this.extra = request.extra;
            this.indexId = request.indexId;
            this.overlapSize = request.overlapSize;
            this.separator = request.separator;
            this.sourceType = request.sourceType;
        } 

        /**
         * <p>The ID of the workspace to which the knowledge base belongs. For information about how to obtain the workspace ID, see <a href="https://help.aliyun.com/document_detail/2587495.html">How to use a workspace</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>llm-3shx2gu255oqxxxx</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The list of category IDs.</p>
         */
        public Builder categoryIds(java.util.List<String> categoryIds) {
            String categoryIdsShrink = shrink(categoryIds, "CategoryIds", "json");
            this.putQueryParameter("CategoryIds", categoryIdsShrink);
            this.categoryIds = categoryIds;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;
         * Specifies whether to enable custom chunking. This setting applies only to the files that you append in this request. For more information, see <a href="https://help.aliyun.com/document_detail/2807740.html">Knowledge base</a>. Valid values (you cannot specify multiple values at the same time):</p>
         * <ul>
         * <li><strong>length</strong>: chunk by length. The text is strictly chunked based on the ChunkSize and OverlapSize values that you specify. If you do not specify these two parameters, the system uses the default values (ChunkSize is 500 and OverlapSize is 100). Chunking by length does not support the Separator parameter. Even if you specify it, it does not take effect.</li>
         * <li><strong>page</strong>: chunk by page. If you specify ChunkSize, it is taken into account during chunking. If you do not specify it, the default value 500 is used. Chunking by page does not support the OverlapSize and Separator parameters. Even if you specify them, they do not take effect.</li>
         * <li><strong>h1</strong> to <strong>h5</strong>: chunk by heading of the corresponding level (h1 is the first-level heading, and so on. The deepest supported level is h5, which is the fifth-level heading). If you specify ChunkSize, it is taken into account during chunking. If you do not specify it, the default value 500 is used. Chunking by heading does not support the OverlapSize and Separator parameters. Even if you specify them, they do not take effect.</li>
         * <li><strong>regex</strong>: chunk by regular expression. In this case, you must specify the Separator parameter. If you specify ChunkSize, it is taken into account during chunking. If you do not specify it, the default value 500 is used. Chunking by regular expression does not support the OverlapSize parameter. Even if you specify it, it does not take effect.</li>
         * </ul>
         * <p>The default value is empty, which indicates intelligent chunking.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;</p>
         * <blockquote>
         * <p>This parameter is not available. Do not specify this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>length</p>
         */
        public Builder chunkMode(String chunkMode) {
            this.putQueryParameter("ChunkMode", chunkMode);
            this.chunkMode = chunkMode;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;
         * The chunk size, which is the maximum number of characters that you want each text chunk to contain. This setting applies only to the files that you append in this request. If the text exceeds this length:</p>
         * <ul>
         * <li><strong>Intelligent chunking</strong> (you do not specify chunkMode): the text is likely to be truncated.</li>
         * <li><strong>Custom chunking</strong> (you specify chunkMode): the text is forcibly split.</li>
         * </ul>
         * <p>Valid values: 1 to 6000. If you do not specify this parameter, the default value 500 is used.</p>
         * <p>For more information, see <a href="https://help.aliyun.com/document_detail/2807740.html">Knowledge base</a>.</p>
         * <blockquote>
         * <p>Note that if you specify the ChunkSize parameter and set it to a value less than 100, you must specify the OverlapSize parameter. You can also choose not to specify these two parameters, and the system uses the default values.</p>
         * </blockquote>
         * <p>&lt;props=&quot;intl&quot;&gt;</p>
         * <blockquote>
         * <p>This parameter is not available. Do not specify this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        public Builder chunkSize(Integer chunkSize) {
            this.putQueryParameter("ChunkSize", chunkSize);
            this.chunkSize = chunkSize;
            return this;
        }

        /**
         * <p>The list of file IDs.</p>
         */
        public Builder documentIds(java.util.List<String> documentIds) {
            String documentIdsShrink = shrink(documentIds, "DocumentIds", "json");
            this.putQueryParameter("DocumentIds", documentIdsShrink);
            this.documentIds = documentIds;
            return this;
        }

        /**
         * <p>Specifies whether to enable header concatenation for Excel files. After this feature is enabled, the knowledge base treats the first row of data in all XLSX and XLS files as the header and automatically concatenates it to each text chunk (data row). This prevents the large language model from mistakenly treating the header as a normal data row.</p>
         * <blockquote>
         * <p>We recommend that you enable this feature only when all imported files are in XLSX or XLS format and contain headers. Otherwise, do not enable this feature.</p>
         * </blockquote>
         * <p>Valid values:</p>
         * <ul>
         * <li>true: enabled</li>
         * <li>false: disabled</li>
         * </ul>
         * <p>Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enableHeaders(Boolean enableHeaders) {
            this.putQueryParameter("EnableHeaders", enableHeaders);
            this.enableHeaders = enableHeaders;
            return this;
        }

        /**
         * <p>The optional extended information, which contains the uniqueId string field.</p>
         */
        public Builder extra(Extra extra) {
            String extraShrink = shrink(extra, "Extra", "json");
            this.putQueryParameter("Extra", extraShrink);
            this.extra = extra;
            return this;
        }

        /**
         * <p>The ID of the knowledge base, which is the Data.Id value returned by the <strong>CreateIndex</strong> operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>79c0alxxxx</p>
         */
        public Builder indexId(String indexId) {
            this.putQueryParameter("IndexId", indexId);
            this.indexId = indexId;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;
         * The chunk overlap size. This setting applies only to the files that you append in this request. It specifies the number of overlapping characters between the current text chunk and the previous text chunk. For more information, see <a href="https://help.aliyun.com/document_detail/2807740.html">Knowledge base</a>. Valid values: 0 to 1024.</p>
         * <p>If you do not specify this parameter, the default value 100 is used.</p>
         * <blockquote>
         * <p>Note that the value of OverlapSize must be less than the value of ChunkSize. Otherwise, chunking exceptions occur.</p>
         * </blockquote>
         * <p>&lt;props=&quot;intl&quot;&gt;</p>
         * <blockquote>
         * <p>This parameter is not available. Do not specify this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        public Builder overlapSize(Integer overlapSize) {
            this.putQueryParameter("OverlapSize", overlapSize);
            this.overlapSize = overlapSize;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;
         * The sentence separator. This parameter takes effect only when chunkMode is set to <strong>regex</strong>. Otherwise, it does not take effect even if you specify it. You can specify a regular expression (only one is supported) to split the file into small text chunks. For more information, see <a href="https://help.aliyun.com/document_detail/2807740.html">Knowledge base</a>.</p>
         * <p>If you use intelligent chunking (you do not specify chunkMode), keep the default empty value.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;</p>
         * <blockquote>
         * <p>This parameter is not available. Do not specify this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>(?&lt;=。)</p>
         */
        public Builder separator(String separator) {
            this.putQueryParameter("Separator", separator);
            this.separator = separator;
            return this;
        }

        /**
         * <p>The type of the data source. Valid values:</p>
         * <ul>
         * <li>DATA_CENTER_CATEGORY: category. This value indicates that all documents under a specified category in &lt;props=&quot;china&quot;&gt;<a href="https://bailian.console.aliyun.com/?tab=app#/data-center">Application Data</a>&lt;props=&quot;intl&quot;&gt;<a href="https://modelstudio.console.alibabacloud.com/?tab=app#/data-center">Application Data</a> are imported. You can import documents from multiple categories.</li>
         * <li>DATA_CENTER_FILE: document. This value indicates that specified files in &lt;props=&quot;china&quot;&gt;<a href="https://bailian.console.aliyun.com/?tab=app#/data-center">Application Data</a>&lt;props=&quot;intl&quot;&gt;<a href="https://modelstudio.console.alibabacloud.com/?tab=app#/data-center">Application Data</a> are imported. You can import multiple files.</li>
         * </ul>
         * <blockquote>
         * <p>If you set this parameter to DATA_CENTER_CATEGORY, you must specify the CategoryIds parameter. If you set this parameter to DATA_CENTER_FILE, you must specify the DocumentIds parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DATA_CENTER_FILE</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        @Override
        public SubmitIndexAddDocumentsJobRequest build() {
            return new SubmitIndexAddDocumentsJobRequest(this);
        } 

    } 

    /**
     * 
     * {@link SubmitIndexAddDocumentsJobRequest} extends {@link TeaModel}
     *
     * <p>SubmitIndexAddDocumentsJobRequest</p>
     */
    public static class Extra extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("uniqueId")
        private String uniqueId;

        private Extra(Builder builder) {
            this.uniqueId = builder.uniqueId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Extra create() {
            return builder().build();
        }

        /**
         * @return uniqueId
         */
        public String getUniqueId() {
            return this.uniqueId;
        }

        public static final class Builder {
            private String uniqueId; 

            private Builder() {
            } 

            private Builder(Extra model) {
                this.uniqueId = model.uniqueId;
            } 

            /**
             * <p>The custom unique identifier of the caller in the extended information.</p>
             * 
             * <strong>example:</strong>
             * <p>customer-123</p>
             */
            public Builder uniqueId(String uniqueId) {
                this.uniqueId = uniqueId;
                return this;
            }

            public Extra build() {
                return new Extra(this);
            } 

        } 

    }
}
