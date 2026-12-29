// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link SearchKnowledgeBaseResponseBody} extends {@link TeaModel}
 *
 * <p>SearchKnowledgeBaseResponseBody</p>
 */
public class SearchKnowledgeBaseResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private SearchKnowledgeBaseResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SearchKnowledgeBaseResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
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
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(SearchKnowledgeBaseResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The stable result code.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The published results that the caller has permission to access.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The actual HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The description of the data masking result.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request tracking ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A00000-0000-0000-0000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public SearchKnowledgeBaseResponseBody build() {
            return new SearchKnowledgeBaseResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SearchKnowledgeBaseResponseBody} extends {@link TeaModel}
     *
     * <p>SearchKnowledgeBaseResponseBody</p>
     */
    public static class Location extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("boxPx")
        private java.util.List<Integer> boxPx;

        @com.aliyun.core.annotation.NameInMap("endMs")
        private Long endMs;

        @com.aliyun.core.annotation.NameInMap("figure")
        private Integer figure;

        @com.aliyun.core.annotation.NameInMap("kind")
        private String kind;

        @com.aliyun.core.annotation.NameInMap("matchedFrameMs")
        private Long matchedFrameMs;

        @com.aliyun.core.annotation.NameInMap("page")
        private Integer page;

        @com.aliyun.core.annotation.NameInMap("pageSizePx")
        private java.util.List<Integer> pageSizePx;

        @com.aliyun.core.annotation.NameInMap("paragraph")
        private Integer paragraph;

        @com.aliyun.core.annotation.NameInMap("slide")
        private Integer slide;

        @com.aliyun.core.annotation.NameInMap("startMs")
        private Long startMs;

        private Location(Builder builder) {
            this.boxPx = builder.boxPx;
            this.endMs = builder.endMs;
            this.figure = builder.figure;
            this.kind = builder.kind;
            this.matchedFrameMs = builder.matchedFrameMs;
            this.page = builder.page;
            this.pageSizePx = builder.pageSizePx;
            this.paragraph = builder.paragraph;
            this.slide = builder.slide;
            this.startMs = builder.startMs;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Location create() {
            return builder().build();
        }

        /**
         * @return boxPx
         */
        public java.util.List<Integer> getBoxPx() {
            return this.boxPx;
        }

        /**
         * @return endMs
         */
        public Long getEndMs() {
            return this.endMs;
        }

        /**
         * @return figure
         */
        public Integer getFigure() {
            return this.figure;
        }

        /**
         * @return kind
         */
        public String getKind() {
            return this.kind;
        }

        /**
         * @return matchedFrameMs
         */
        public Long getMatchedFrameMs() {
            return this.matchedFrameMs;
        }

        /**
         * @return page
         */
        public Integer getPage() {
            return this.page;
        }

        /**
         * @return pageSizePx
         */
        public java.util.List<Integer> getPageSizePx() {
            return this.pageSizePx;
        }

        /**
         * @return paragraph
         */
        public Integer getParagraph() {
            return this.paragraph;
        }

        /**
         * @return slide
         */
        public Integer getSlide() {
            return this.slide;
        }

        /**
         * @return startMs
         */
        public Long getStartMs() {
            return this.startMs;
        }

        public static final class Builder {
            private java.util.List<Integer> boxPx; 
            private Long endMs; 
            private Integer figure; 
            private String kind; 
            private Long matchedFrameMs; 
            private Integer page; 
            private java.util.List<Integer> pageSizePx; 
            private Integer paragraph; 
            private Integer slide; 
            private Long startMs; 

            private Builder() {
            } 

            private Builder(Location model) {
                this.boxPx = model.boxPx;
                this.endMs = model.endMs;
                this.figure = model.figure;
                this.kind = model.kind;
                this.matchedFrameMs = model.matchedFrameMs;
                this.page = model.page;
                this.pageSizePx = model.pageSizePx;
                this.paragraph = model.paragraph;
                this.slide = model.slide;
                this.startMs = model.startMs;
            } 

            /**
             * <p>The left, top, right, and bottom boundaries relative to the upper-left corner of the page. This field is omitted if the image cannot be located.</p>
             * 
             * <strong>example:</strong>
             * <p>[50,80,850,620]</p>
             */
            public Builder boxPx(java.util.List<Integer> boxPx) {
                this.boxPx = boxPx;
                return this;
            }

            /**
             * <p>The start time of the segment in milliseconds relative to the beginning of the original media.</p>
             * 
             * <strong>example:</strong>
             * <p>768000</p>
             */
            public Builder endMs(Long endMs) {
                this.endMs = endMs;
                return this;
            }

            /**
             * <p>The sequence number of the image at the corresponding location, starting from 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder figure(Integer figure) {
                this.figure = figure;
                return this;
            }

            /**
             * <p>The type of location. page indicates a page, slide indicates a slide, paragraph indicates a paragraph, image indicates a full image, and time indicates a time interval.</p>
             * 
             * <strong>example:</strong>
             * <p>page</p>
             */
            public Builder kind(String kind) {
                this.kind = kind;
                return this;
            }

            /**
             * <p>The timestamp in milliseconds of the video frame matched by visual retrieval.</p>
             * 
             * <strong>example:</strong>
             * <p>754000</p>
             */
            public Builder matchedFrameMs(Long matchedFrameMs) {
                this.matchedFrameMs = matchedFrameMs;
                return this;
            }

            /**
             * <p>The page number starting from 1. This field is returned only when kind is page.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * <p>The width and height of the page in pixels. This field is omitted if the page cannot be located.</p>
             * 
             * <strong>example:</strong>
             * <p>[1200,1600]</p>
             */
            public Builder pageSizePx(java.util.List<Integer> pageSizePx) {
                this.pageSizePx = pageSizePx;
                return this;
            }

            /**
             * <p>The paragraph number starting from 1. This field is returned only when kind is paragraph.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder paragraph(Integer paragraph) {
                this.paragraph = paragraph;
                return this;
            }

            /**
             * <p>The slide number starting from 1. This field is returned only when kind is slide.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder slide(Integer slide) {
                this.slide = slide;
                return this;
            }

            /**
             * <p>The start time of the segment in milliseconds relative to the beginning of the original media.</p>
             * 
             * <strong>example:</strong>
             * <p>750000</p>
             */
            public Builder startMs(Long startMs) {
                this.startMs = startMs;
                return this;
            }

            public Location build() {
                return new Location(this);
            } 

        } 

    }
    /**
     * 
     * {@link SearchKnowledgeBaseResponseBody} extends {@link TeaModel}
     *
     * <p>SearchKnowledgeBaseResponseBody</p>
     */
    public static class Scores extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fusion")
        private Double fusion;

        @com.aliyun.core.annotation.NameInMap("keyword")
        private Double keyword;

        @com.aliyun.core.annotation.NameInMap("rerank")
        private Double rerank;

        @com.aliyun.core.annotation.NameInMap("vector")
        private Double vector;

        @com.aliyun.core.annotation.NameInMap("visual")
        private Double visual;

        private Scores(Builder builder) {
            this.fusion = builder.fusion;
            this.keyword = builder.keyword;
            this.rerank = builder.rerank;
            this.vector = builder.vector;
            this.visual = builder.visual;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Scores create() {
            return builder().build();
        }

        /**
         * @return fusion
         */
        public Double getFusion() {
            return this.fusion;
        }

        /**
         * @return keyword
         */
        public Double getKeyword() {
            return this.keyword;
        }

        /**
         * @return rerank
         */
        public Double getRerank() {
            return this.rerank;
        }

        /**
         * @return vector
         */
        public Double getVector() {
            return this.vector;
        }

        /**
         * @return visual
         */
        public Double getVisual() {
            return this.visual;
        }

        public static final class Builder {
            private Double fusion; 
            private Double keyword; 
            private Double rerank; 
            private Double vector; 
            private Double visual; 

            private Builder() {
            } 

            private Builder(Scores model) {
                this.fusion = model.fusion;
                this.keyword = model.keyword;
                this.rerank = model.rerank;
                this.vector = model.vector;
                this.visual = model.visual;
            } 

            /**
             * <p>The normalized score of the fusion stage. This score is not returned if the stage is not used.</p>
             * 
             * <strong>example:</strong>
             * <p>0.85</p>
             */
            public Builder fusion(Double fusion) {
                this.fusion = fusion;
                return this;
            }

            /**
             * <p>The normalized score of the keyword channel. This score is not returned if the channel is not used.</p>
             * 
             * <strong>example:</strong>
             * <p>0.8</p>
             */
            public Builder keyword(Double keyword) {
                this.keyword = keyword;
                return this;
            }

            /**
             * <p>The normalized score of the reranking stage. This score is not returned if the stage is not used.</p>
             * 
             * <strong>example:</strong>
             * <p>0.92</p>
             */
            public Builder rerank(Double rerank) {
                this.rerank = rerank;
                return this;
            }

            /**
             * <p>The normalized score for the vector channel. This field is not returned if the vector channel is not involved.</p>
             * 
             * <strong>example:</strong>
             * <p>0.9</p>
             */
            public Builder vector(Double vector) {
                this.vector = vector;
                return this;
            }

            /**
             * <p>The normalized score of the visual vector channel for the image-text model. This score is returned only when a visual vector match occurs.</p>
             * 
             * <strong>example:</strong>
             * <p>0.85</p>
             */
            public Builder visual(Double visual) {
                this.visual = visual;
                return this;
            }

            public Scores build() {
                return new Scores(this);
            } 

        } 

    }
    /**
     * 
     * {@link SearchKnowledgeBaseResponseBody} extends {@link TeaModel}
     *
     * <p>SearchKnowledgeBaseResponseBody</p>
     */
    public static class Chunks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("assetId")
        private String assetId;

        @com.aliyun.core.annotation.NameInMap("assetName")
        private String assetName;

        @com.aliyun.core.annotation.NameInMap("chunkSeq")
        private Integer chunkSeq;

        @com.aliyun.core.annotation.NameInMap("chunkToken")
        private String chunkToken;

        @com.aliyun.core.annotation.NameInMap("chunkType")
        private String chunkType;

        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("contentSource")
        private String contentSource;

        @com.aliyun.core.annotation.NameInMap("contentType")
        private String contentType;

        @com.aliyun.core.annotation.NameInMap("expiresAt")
        private String expiresAt;

        @com.aliyun.core.annotation.NameInMap("fileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("location")
        private Location location;

        @com.aliyun.core.annotation.NameInMap("mediaToken")
        private String mediaToken;

        @com.aliyun.core.annotation.NameInMap("mediaUrl")
        private String mediaUrl;

        @com.aliyun.core.annotation.NameInMap("score")
        private Double score;

        @com.aliyun.core.annotation.NameInMap("scores")
        private Scores scores;

        @com.aliyun.core.annotation.NameInMap("sourceLocation")
        private String sourceLocation;

        @com.aliyun.core.annotation.NameInMap("titlePath")
        private String titlePath;

        private Chunks(Builder builder) {
            this.assetId = builder.assetId;
            this.assetName = builder.assetName;
            this.chunkSeq = builder.chunkSeq;
            this.chunkToken = builder.chunkToken;
            this.chunkType = builder.chunkType;
            this.content = builder.content;
            this.contentSource = builder.contentSource;
            this.contentType = builder.contentType;
            this.expiresAt = builder.expiresAt;
            this.fileName = builder.fileName;
            this.location = builder.location;
            this.mediaToken = builder.mediaToken;
            this.mediaUrl = builder.mediaUrl;
            this.score = builder.score;
            this.scores = builder.scores;
            this.sourceLocation = builder.sourceLocation;
            this.titlePath = builder.titlePath;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Chunks create() {
            return builder().build();
        }

        /**
         * @return assetId
         */
        public String getAssetId() {
            return this.assetId;
        }

        /**
         * @return assetName
         */
        public String getAssetName() {
            return this.assetName;
        }

        /**
         * @return chunkSeq
         */
        public Integer getChunkSeq() {
            return this.chunkSeq;
        }

        /**
         * @return chunkToken
         */
        public String getChunkToken() {
            return this.chunkToken;
        }

        /**
         * @return chunkType
         */
        public String getChunkType() {
            return this.chunkType;
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return contentSource
         */
        public String getContentSource() {
            return this.contentSource;
        }

        /**
         * @return contentType
         */
        public String getContentType() {
            return this.contentType;
        }

        /**
         * @return expiresAt
         */
        public String getExpiresAt() {
            return this.expiresAt;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return location
         */
        public Location getLocation() {
            return this.location;
        }

        /**
         * @return mediaToken
         */
        public String getMediaToken() {
            return this.mediaToken;
        }

        /**
         * @return mediaUrl
         */
        public String getMediaUrl() {
            return this.mediaUrl;
        }

        /**
         * @return score
         */
        public Double getScore() {
            return this.score;
        }

        /**
         * @return scores
         */
        public Scores getScores() {
            return this.scores;
        }

        /**
         * @return sourceLocation
         */
        public String getSourceLocation() {
            return this.sourceLocation;
        }

        /**
         * @return titlePath
         */
        public String getTitlePath() {
            return this.titlePath;
        }

        public static final class Builder {
            private String assetId; 
            private String assetName; 
            private Integer chunkSeq; 
            private String chunkToken; 
            private String chunkType; 
            private String content; 
            private String contentSource; 
            private String contentType; 
            private String expiresAt; 
            private String fileName; 
            private Location location; 
            private String mediaToken; 
            private String mediaUrl; 
            private Double score; 
            private Scores scores; 
            private String sourceLocation; 
            private String titlePath; 

            private Builder() {
            } 

            private Builder(Chunks model) {
                this.assetId = model.assetId;
                this.assetName = model.assetName;
                this.chunkSeq = model.chunkSeq;
                this.chunkToken = model.chunkToken;
                this.chunkType = model.chunkType;
                this.content = model.content;
                this.contentSource = model.contentSource;
                this.contentType = model.contentType;
                this.expiresAt = model.expiresAt;
                this.fileName = model.fileName;
                this.location = model.location;
                this.mediaToken = model.mediaToken;
                this.mediaUrl = model.mediaUrl;
                this.score = model.score;
                this.scores = model.scores;
                this.sourceLocation = model.sourceLocation;
                this.titlePath = model.titlePath;
            } 

            /**
             * <p>The asset to which the matched chunk belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>asset-001</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The display name of the matched asset.</p>
             * 
             * <strong>example:</strong>
             * <p>guide.pdf</p>
             */
            public Builder assetName(String assetName) {
                this.assetName = assetName;
                return this;
            }

            /**
             * <p>The logical sequence number starting from 1 within the published asset.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder chunkSeq(Integer chunkSeq) {
                this.chunkSeq = chunkSeq;
                return this;
            }

            /**
             * <p>The opaque token passed back as-is during updates. It is verified against the current published results at the beginning of the request, and an error is reported if it has expired. After a simple start/stop operation, it does not follow newly published concurrent results, and must not be parsed or generated manually.</p>
             * 
             * <strong>example:</strong>
             * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
             */
            public Builder chunkToken(String chunkToken) {
                this.chunkToken = chunkToken;
                return this;
            }

            /**
             * <p>The type of the chunk. TEXT indicates body text, IMAGE indicates a standalone image or an image in a document, and AUDIO and VIDEO indicate audio and video segments. If omitted, it is processed as TEXT.</p>
             * 
             * <strong>example:</strong>
             * <p>IMAGE</p>
             */
            public Builder chunkType(String chunkType) {
                this.chunkType = chunkType;
                return this;
            }

            /**
             * <p>The chunk content that has passed the permission, enablement status, and published version verification.</p>
             * 
             * <strong>example:</strong>
             * <p>Welcome to the product</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The source of the text. OCR indicates recognized text, CAPTION indicates image captions, OCR_AND_CAPTION indicates a combination of both, ASR indicates transcription, SUBTITLE indicates subtitles, MIXED indicates multiple sources, and NONE indicates no text.</p>
             * 
             * <strong>example:</strong>
             * <p>OCR</p>
             */
            public Builder contentSource(String contentSource) {
                this.contentSource = contentSource;
                return this;
            }

            /**
             * <p>The MIME type of the media file corresponding to the signed URL.</p>
             * 
             * <strong>example:</strong>
             * <p>video/mp4</p>
             */
            public Builder contentType(String contentType) {
                this.contentType = contentType;
                return this;
            }

            /**
             * <p>The UTC time when the signed media URL expires.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-17T10:00:45Z</p>
             */
            public Builder expiresAt(String expiresAt) {
                this.expiresAt = expiresAt;
                return this;
            }

            /**
             * <p>The file name consistent with the published original file, which is not affected by changes to the asset display name.</p>
             * 
             * <strong>example:</strong>
             * <p>guide.pdf</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The location of the chunk, such as the document page number, paragraph, full image, or the start and end time of an audio or video segment.</p>
             */
            public Builder location(Location location) {
                this.location = location;
                return this;
            }

            /**
             * <p>The token is valid for 15 minutes. Users with the agentcore:GetChunkMediaUrl permission for the target knowledge base can pass this token as-is to GetChunkMediaUrl to obtain the signed media URL for the chunk. Query again after the token expires.</p>
             * 
             * <strong>example:</strong>
             * <p>mt-example</p>
             */
            public Builder mediaToken(String mediaToken) {
                this.mediaToken = mediaToken;
                return this;
            }

            /**
             * <p>The signed media URL returned directly in URL mode. It is valid for 15 minutes, subject to expiresAt. Do not persist or log this URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/media/clip.mp4">https://example.com/media/clip.mp4</a></p>
             */
            public Builder mediaUrl(String mediaUrl) {
                this.mediaUrl = mediaUrl;
                return this;
            }

            /**
             * <p>The ranking score interpreted by scoreType. Normalization is not guaranteed, and scores cannot be directly compared across different modes or queries.</p>
             * 
             * <strong>example:</strong>
             * <p>0.0325</p>
             */
            public Builder score(Double score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The detailed normalized scores for the vector, keyword, fusion, and reranking stages. Stages that are not involved are not returned.</p>
             */
            public Builder scores(Scores scores) {
                this.scores = scores;
                return this;
            }

            /**
             * <p>The source location, such as p.3 for a PDF page, s.2 for a PPT slide, or a worksheet name. This field is not returned if the location cannot be mapped.</p>
             * 
             * <strong>example:</strong>
             * <p>p.3</p>
             */
            public Builder sourceLocation(String sourceLocation) {
                this.sourceLocation = sourceLocation;
                return this;
            }

            /**
             * <p>The title hierarchy to which the matched chunk belongs. This field is not returned if the hierarchy cannot be located.</p>
             * 
             * <strong>example:</strong>
             * <p>Product Guide &gt; Configuration</p>
             */
            public Builder titlePath(String titlePath) {
                this.titlePath = titlePath;
                return this;
            }

            public Chunks build() {
                return new Chunks(this);
            } 

        } 

    }
    /**
     * 
     * {@link SearchKnowledgeBaseResponseBody} extends {@link TeaModel}
     *
     * <p>SearchKnowledgeBaseResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunks")
        private java.util.List<Chunks> chunks;

        @com.aliyun.core.annotation.NameInMap("scoreType")
        private String scoreType;

        @com.aliyun.core.annotation.NameInMap("timeSpent")
        private Long timeSpent;

        private Data(Builder builder) {
            this.chunks = builder.chunks;
            this.scoreType = builder.scoreType;
            this.timeSpent = builder.timeSpent;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return chunks
         */
        public java.util.List<Chunks> getChunks() {
            return this.chunks;
        }

        /**
         * @return scoreType
         */
        public String getScoreType() {
            return this.scoreType;
        }

        /**
         * @return timeSpent
         */
        public Long getTimeSpent() {
            return this.timeSpent;
        }

        public static final class Builder {
            private java.util.List<Chunks> chunks; 
            private String scoreType; 
            private Long timeSpent; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.chunks = model.chunks;
                this.scoreType = model.scoreType;
                this.timeSpent = model.timeSpent;
            } 

            /**
             * <p>The final authorized and published candidates. The number of candidates may be less than topK. If a backend failure occurs, an error is returned instead of a fake success with empty results.</p>
             */
            public Builder chunks(java.util.List<Chunks> chunks) {
                this.chunks = chunks;
                return this;
            }

            /**
             * <p>The actual final ranking stage, such as keyword, vector, rrf, weighted, or rerank. This does not replace the detailed scores.</p>
             * 
             * <strong>example:</strong>
             * <p>rrf</p>
             */
            public Builder scoreType(String scoreType) {
                this.scoreType = scoreType;
                return this;
            }

            /**
             * <p>The server-side processing duration for this knowledge base retrieval, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>120</p>
             */
            public Builder timeSpent(Long timeSpent) {
                this.timeSpent = timeSpent;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
